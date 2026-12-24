package tn.zitouna.recolteservice.dto;

import java.math.BigDecimal;

/** Données d'un verger renvoyées par l'API. */
public record VergerResponse(
        Long id,
        String nom,
        String region,
        BigDecimal superficieHectares,
        String nomProducteur,
        String emailProducteur
) {
}
