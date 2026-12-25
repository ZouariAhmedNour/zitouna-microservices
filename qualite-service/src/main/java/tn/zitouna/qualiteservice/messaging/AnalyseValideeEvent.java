package tn.zitouna.qualiteservice.messaging;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Message publié après chaque analyse.
 * Il contient tout ce dont les consommateurs ont besoin, pour leur éviter un appel en retour.
 */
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
