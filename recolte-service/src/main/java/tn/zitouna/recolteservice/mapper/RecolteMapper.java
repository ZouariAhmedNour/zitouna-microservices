package tn.zitouna.recolteservice.mapper;

import org.springframework.stereotype.Component;
import tn.zitouna.recolteservice.dto.LotResponse;
import tn.zitouna.recolteservice.dto.VergerRequest;
import tn.zitouna.recolteservice.dto.VergerResponse;
import tn.zitouna.recolteservice.entity.LotOlives;
import tn.zitouna.recolteservice.entity.Verger;

/** Convertit les entités en DTO, et inversement. */
@Component
public class RecolteMapper {

    public Verger toEntity(VergerRequest request) {
        return new Verger(request.nom(), request.region(), request.superficieHectares(),
                request.nomProducteur(), request.emailProducteur());
    }

    public VergerResponse toResponse(Verger verger) {
        return new VergerResponse(verger.getId(), verger.getNom(), verger.getRegion(),
                verger.getSuperficieHectares(), verger.getNomProducteur(),
                verger.getEmailProducteur());
    }

    public LotResponse toResponse(LotOlives lot) {
        return new LotResponse(lot.getId(), lot.getCode(), lot.getVariete(),
                lot.getQuantiteKg(), lot.getDateRecolte(), lot.getStatut(),
                toResponse(lot.getVerger()));
    }
}
