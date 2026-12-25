package tn.zitouna.qualiteservice.service;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.zitouna.qualiteservice.client.LotHuileDto;
import tn.zitouna.qualiteservice.client.LotOlivesDto;
import tn.zitouna.qualiteservice.client.RecolteClient;
import tn.zitouna.qualiteservice.client.TriturationClient;
import tn.zitouna.qualiteservice.dto.AnalyseRequest;
import tn.zitouna.qualiteservice.dto.AnalyseResponse;
import tn.zitouna.qualiteservice.dto.CertificatPublic;
import tn.zitouna.qualiteservice.entity.Analyse;
import tn.zitouna.qualiteservice.entity.Categorie;
import tn.zitouna.qualiteservice.entity.Certificat;
import tn.zitouna.qualiteservice.entity.OrigineHuile;
import tn.zitouna.qualiteservice.exception.ConflitException;
import tn.zitouna.qualiteservice.exception.RessourceIntrouvableException;
import tn.zitouna.qualiteservice.messaging.AnalyseValideeEvent;
import tn.zitouna.qualiteservice.repository.AnalyseRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Logique métier des analyses et de la certification. */
@Service
@Transactional(readOnly = true)
public class AnalyseService {

    private final AnalyseRepository analyseRepository;
    private final TriturationClient triturationClient;
    private final RecolteClient recolteClient;
    private final ClassementHuile classementHuile;
    private final ApplicationEventPublisher eventPublisher;

    public AnalyseService(AnalyseRepository analyseRepository,
                          TriturationClient triturationClient,
                          RecolteClient recolteClient,
                          ClassementHuile classementHuile,
                          ApplicationEventPublisher eventPublisher) {
        this.analyseRepository = analyseRepository;
        this.triturationClient = triturationClient;
        this.recolteClient = recolteClient;
        this.classementHuile = classementHuile;
        this.eventPublisher = eventPublisher;
    }

    public List<AnalyseResponse> lister() {
        return analyseRepository.findAll().stream().map(AnalyseResponse::depuis).toList();
    }

    public AnalyseResponse trouver(Long id) {
        return analyseRepository.findById(id)
                .map(AnalyseResponse::depuis)
                .orElseThrow(() -> new RessourceIntrouvableException("Analyse introuvable : " + id));
    }

    /** Vide si aucun certificat ne porte ce numéro. */
    public Optional<CertificatPublic> trouverCertificat(String numero) {
        return analyseRepository.findByCertificatNumero(numero).map(CertificatPublic::depuis);
    }

    @Transactional
    public AnalyseResponse analyser(AnalyseRequest request) {
        if (analyseRepository.existsByLotHuileId(request.lotHuileId())) {
            throw new ConflitException("Ce lot d'huile a déjà été analysé");
        }

        // 1. Appels synchrones : ces données sont nécessaires pour décider
        LotHuileDto lotHuile = triturationClient.trouverLotHuile(request.lotHuileId());
        if (request.dateAnalyse().isBefore(lotHuile.datePressage())) {
            throw new ConflitException("L'analyse ne peut pas précéder le pressage");
        }
        LotOlivesDto lotOlives = recolteClient.trouverLot(lotHuile.lotOlivesId());

        // 2. Classement et décision
        Categorie categorie = classementHuile.classer(request.acidite());
        String motifRefus = motifRefus(categorie, lotHuile);
        Certificat certificat = motifRefus == null
                ? new Certificat(genererNumero(request.dateAnalyse().getYear()), LocalDate.now(),
                        origine(lotHuile, lotOlives))
                : null;

        // 3. Enregistrement
        Analyse analyse = analyseRepository.save(new Analyse(lotHuile.id(), lotHuile.code(),
                lotOlives.id(), request.acidite(), categorie, motifRefus,
                request.laborantin(), request.dateAnalyse(), certificat));

        // 4. Annonce asynchrone, envoyée à RabbitMQ après le commit
        eventPublisher.publishEvent(creerEvent(analyse, lotHuile, lotOlives));

        return AnalyseResponse.depuis(analyse);
    }

    /** Renvoie null si l'huile est conforme. */
    private String motifRefus(Categorie categorie, LotHuileDto lotHuile) {
        if (categorie == Categorie.DECLASSEE) {
            return "Acidité trop élevée";
        }
        if ("SUSPECT".equals(lotHuile.controle())) {
            return lotHuile.motifControle();
        }
        return null;
    }

    /** Copie dans le certificat les informations destinées au consommateur. */
    private OrigineHuile origine(LotHuileDto lotHuile, LotOlivesDto lotOlives) {
        LotOlivesDto.VergerDto verger = lotOlives.verger();
        return new OrigineHuile(verger.nomProducteur(), verger.nom(), verger.region(),
                lotOlives.variete(), lotOlives.dateRecolte(), lotHuile.moulin(),
                lotHuile.datePressage(), lotHuile.volumeLitres());
    }

    private AnalyseValideeEvent creerEvent(Analyse analyse, LotHuileDto lotHuile,
                                           LotOlivesDto lotOlives) {
        Certificat certificat = analyse.getCertificat();
        LotOlivesDto.VergerDto verger = lotOlives.verger();
        return new AnalyseValideeEvent(lotOlives.id(), lotOlives.code(), lotHuile.code(),
                lotHuile.volumeLitres(), analyse.getAcidite(), analyse.getCategorie().name(),
                certificat != null, certificat != null ? certificat.getNumero() : null,
                analyse.getMotifRefus(), analyse.getDateAnalyse(), lotOlives.variete(),
                verger.nom(), verger.region(), verger.nomProducteur(), verger.emailProducteur());
    }

    /** Numéro public du certificat, par exemple CERT-2026-A1B2C3D4. */
    private String genererNumero(int annee) {
        String suffixe = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "CERT-" + annee + "-" + suffixe;
    }
}
