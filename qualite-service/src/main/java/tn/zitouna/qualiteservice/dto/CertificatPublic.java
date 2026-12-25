package tn.zitouna.qualiteservice.dto;

import tn.zitouna.qualiteservice.entity.Analyse;
import tn.zitouna.qualiteservice.entity.Categorie;
import tn.zitouna.qualiteservice.entity.Certificat;
import tn.zitouna.qualiteservice.entity.OrigineHuile;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Informations visibles par tous. L'email du producteur n'y figure pas. */
public record CertificatPublic(
        String numero,
        LocalDate dateEmission,
        String categorie,
        BigDecimal acidite,
        LocalDate dateAnalyse,
        String codeLotHuile,
        OrigineHuile origine
) {

    public static CertificatPublic depuis(Analyse analyse) {
        Certificat certificat = analyse.getCertificat();
        String categorie = analyse.getCategorie() == Categorie.EXTRA_VIERGE
                ? "Huile d'olive extra vierge"
                : "Huile d'olive vierge";
        return new CertificatPublic(certificat.getNumero(), certificat.getDateEmission(),
                categorie, analyse.getAcidite(), analyse.getDateAnalyse(),
                analyse.getCodeLotHuile(), certificat.getOrigine());
    }
}
