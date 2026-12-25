package tn.zitouna.qualiteservice.client;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Informations du lot d'huile utiles à Qualité. */
public record LotHuileDto(
        Long id,
        String code,
        BigDecimal volumeLitres,
        String controle,
        String motifControle,
        Long lotOlivesId,
        String moulin,
        LocalDate datePressage
) {
}
