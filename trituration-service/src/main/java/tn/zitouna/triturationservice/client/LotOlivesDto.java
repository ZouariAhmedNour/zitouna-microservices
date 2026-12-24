package tn.zitouna.triturationservice.client;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Seules les informations du lot utiles à Trituration. */
public record LotOlivesDto(
        Long id,
        String code,
        BigDecimal quantiteKg,
        LocalDate dateRecolte,
        String statut
) {
}
