package tn.zitouna.triturationservice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.zitouna.triturationservice.client.LotOlivesDto;
import tn.zitouna.triturationservice.client.RecolteClient;
import tn.zitouna.triturationservice.dto.LotHuileResponse;
import tn.zitouna.triturationservice.dto.PressageRequest;
import tn.zitouna.triturationservice.entity.LotHuile;
import tn.zitouna.triturationservice.entity.Pressage;
import tn.zitouna.triturationservice.exception.ConflitException;
import tn.zitouna.triturationservice.exception.RessourceIntrouvableException;
import tn.zitouna.triturationservice.repository.LotHuileRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/** Logique métier du pressage. */
@Service
@Transactional(readOnly = true)
public class LotHuileService {

    private final LotHuileRepository lotHuileRepository;
    private final RecolteClient recolteClient;
    private final ControleRendement controleRendement;

    public LotHuileService(LotHuileRepository lotHuileRepository,
                           RecolteClient recolteClient,
                           ControleRendement controleRendement) {
        this.lotHuileRepository = lotHuileRepository;
        this.recolteClient = recolteClient;
        this.controleRendement = controleRendement;
    }

    public List<LotHuileResponse> lister() {
        return lotHuileRepository.findAll().stream().map(LotHuileResponse::depuis).toList();
    }

    public LotHuileResponse trouver(Long id) {
        return lotHuileRepository.findById(id)
                .map(LotHuileResponse::depuis)
                .orElseThrow(() -> new RessourceIntrouvableException(
                        "Lot d'huile introuvable : " + id));
    }

    @Transactional
    public LotHuileResponse presser(PressageRequest request) {
        // 1. Appel synchrone : le lot existe-t-il et est-il disponible ?
        LotOlivesDto lotOlives = recolteClient.trouverLot(request.lotOlivesId());
        if (!"RECOLTE".equals(lotOlives.statut())) {
            throw new ConflitException("Le lot " + lotOlives.code() + " a déjà été pressé");
        }
        if (request.datePressage().isBefore(lotOlives.dateRecolte())) {
            throw new ConflitException("Le pressage ne peut pas précéder la récolte");
        }

        // 2. Calcul et contrôle du rendement
        BigDecimal rendement =
                controleRendement.calculer(request.volumeLitres(), lotOlives.quantiteKg());
        ControleRendement.Resultat resultat = controleRendement.evaluer(rendement);

        // 3. Enregistrement local
        Pressage pressage = new Pressage(lotOlives.id(), lotOlives.code(),
                lotOlives.quantiteKg(), request.moulin(), request.datePressage());
        LotHuile lotHuile = lotHuileRepository.saveAndFlush(new LotHuile(
                genererCode(request.datePressage().getYear()), request.volumeLitres(),
                rendement, resultat.controle(), resultat.motif(), pressage));

        // 4. En dernier : si cet appel échoue, l'enregistrement local est annulé
        recolteClient.presserLot(lotOlives.id());

        return LotHuileResponse.depuis(lotHuile);
    }

    /** Code de traçabilité lisible, par exemple HUILE-2026-A1B2C3D4. */
    private String genererCode(int annee) {
        String suffixe = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "HUILE-" + annee + "-" + suffixe;
    }
}
