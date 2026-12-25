package tn.zitouna.qualiteservice.dto;

import tn.zitouna.qualiteservice.entity.Analyse;
import tn.zitouna.qualiteservice.entity.Categorie;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Résultat d'analyse renvoyé par l'API. */
public record AnalyseResponse(
        Long id,
        Long lotHuileId,
        String codeLotHuile,
        BigDecimal acidite,
        Categorie categorie,
        boolean certifie,
        String numeroCertificat,
        String motifRefus,
        String laborantin,
        LocalDate dateAnalyse
) {

    /** Convertit l'entité en DTO. */
    public static AnalyseResponse depuis(Analyse analyse) {
        boolean certifie = analyse.getCertificat() != null;
        return new AnalyseResponse(analyse.getId(), analyse.getLotHuileId(),
                analyse.getCodeLotHuile(), analyse.getAcidite(), analyse.getCategorie(),
                certifie, certifie ? analyse.getCertificat().getNumero() : null,
                analyse.getMotifRefus(), analyse.getLaborantin(), analyse.getDateAnalyse());
    }
}
