package tn.zitouna.qualiteservice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tn.zitouna.qualiteservice.entity.Categorie;

import java.math.BigDecimal;

/** Classe l'huile selon son acidité. */
@Component
public class ClassementHuile {

    private final BigDecimal maxExtraVierge;
    private final BigDecimal maxVierge;

    public ClassementHuile(@Value("${qualite.acidite-max-extra-vierge}") BigDecimal maxExtraVierge,
                           @Value("${qualite.acidite-max-vierge}") BigDecimal maxVierge) {
        this.maxExtraVierge = maxExtraVierge;
        this.maxVierge = maxVierge;
    }

    public Categorie classer(BigDecimal acidite) {
        if (acidite.compareTo(maxExtraVierge) <= 0) {
            return Categorie.EXTRA_VIERGE;
        }
        if (acidite.compareTo(maxVierge) <= 0) {
            return Categorie.VIERGE;
        }
        return Categorie.DECLASSEE;
    }
}
