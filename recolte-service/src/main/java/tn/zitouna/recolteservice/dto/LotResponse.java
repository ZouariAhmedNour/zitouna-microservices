package tn.zitouna.recolteservice.dto;

import tn.zitouna.recolteservice.entity.StatutLot;
import tn.zitouna.recolteservice.entity.Variete;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Données d'un lot renvoyées par l'API, avec son verger d'origine. */
public record LotResponse(
        Long id,
        String code,
        Variete variete,
        BigDecimal quantiteKg,
        LocalDate dateRecolte,
        StatutLot statut,
        VergerResponse verger
) {
}
