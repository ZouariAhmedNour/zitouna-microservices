package tn.zitouna.notificationservice.messaging;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Message publié par le service Qualité après chaque analyse. */
public record AnalyseValideeEvent(
        Long lotOlivesId,
        String codeLotOlives,
        String codeLotHuile,
        BigDecimal volumeLitres,
        BigDecimal acidite,
        String categorie,
        boolean certifie,
        String numeroCertificat,
        String motifRefus,
        LocalDate dateAnalyse,
        String variete,
        String nomVerger,
        String region,
        String nomProducteur,
        String emailProducteur
) {
}
