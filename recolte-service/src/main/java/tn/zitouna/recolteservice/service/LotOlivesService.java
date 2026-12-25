package tn.zitouna.recolteservice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.zitouna.recolteservice.dto.LotRequest;
import tn.zitouna.recolteservice.dto.LotResponse;
import tn.zitouna.recolteservice.entity.LotOlives;
import tn.zitouna.recolteservice.entity.Verger;
import tn.zitouna.recolteservice.exception.RessourceIntrouvableException;
import tn.zitouna.recolteservice.mapper.RecolteMapper;
import tn.zitouna.recolteservice.repository.LotOlivesRepository;
import tn.zitouna.recolteservice.repository.VergerRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/** Logique métier des lots d'olives. */
@Service
@Transactional(readOnly = true)
public class LotOlivesService {

    private final LotOlivesRepository lotRepository;
    private final VergerRepository vergerRepository;
    private final RecolteMapper mapper;

    public LotOlivesService(LotOlivesRepository lotRepository,
                            VergerRepository vergerRepository,
                            RecolteMapper mapper) {
        this.lotRepository = lotRepository;
        this.vergerRepository = vergerRepository;
        this.mapper = mapper;
    }

    public List<LotResponse> lister() {
        return lotRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    public LotResponse trouver(Long id) {
        return lotRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RessourceIntrouvableException("Lot introuvable : " + id));
    }

    @Transactional
    public LotResponse creer(LotRequest request) {
        // Un lot doit toujours être rattaché à un verger existant
        Verger verger = vergerRepository.findById(request.vergerId())
                .orElseThrow(() -> new RessourceIntrouvableException(
                        "Verger introuvable : " + request.vergerId()));

        LotOlives lot = new LotOlives(genererCode(request.dateRecolte()), request.variete(),
                request.quantiteKg(), request.dateRecolte(), verger);
        return mapper.toResponse(lotRepository.save(lot));
    }

    /** Appelée par le service Trituration. Hibernate enregistre le nouveau statut. */
    @Transactional
    public LotResponse presser(Long id) {
        LotOlives lot = lotRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Lot introuvable : " + id));
        lot.presser();
        return mapper.toResponse(lot);
    }

    /** Appelée à la réception d'un message du service Qualité. */
    @Transactional
    public void cloturer(Long id, boolean certifie) {
        lotRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Lot introuvable : " + id))
                .cloturer(certifie);
    }

    /** Code de traçabilité lisible, par exemple LOT-2026-A1B2C3D4. */
    private String genererCode(LocalDate dateRecolte) {
        String suffixe = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "LOT-" + dateRecolte.getYear() + "-" + suffixe;
    }
}
