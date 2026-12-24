package tn.zitouna.triturationservice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tn.zitouna.triturationservice.entity.Controle;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Repère les déclarations d'huile incohérentes avec la quantité d'olives. */
@Component
public class ControleRendement {

    /** Un litre d'huile d'olive pèse environ 0,916 kg. */
    private static final BigDecimal DENSITE = new BigDecimal("0.916");

    private final BigDecimal minimum;
    private final BigDecimal maximum;

    public ControleRendement(@Value("${trituration.rendement-min}") BigDecimal minimum,
                             @Value("${trituration.rendement-max}") BigDecimal maximum) {
        this.minimum = minimum;
        this.maximum = maximum;
    }

    /** Rendement (%) = masse d'huile / masse d'olives x 100. */
    public BigDecimal calculer(BigDecimal volumeLitres, BigDecimal quantiteOlivesKg) {
        return volumeLitres.multiply(DENSITE)
                .multiply(BigDecimal.valueOf(100))
                .divide(quantiteOlivesKg, 2, RoundingMode.HALF_UP);
    }

    public Resultat evaluer(BigDecimal rendement) {
        if (rendement.compareTo(maximum) > 0) {
            return new Resultat(Controle.SUSPECT,
                    "Rendement trop élevé : mélange avec une autre huile possible");
        }
        if (rendement.compareTo(minimum) < 0) {
            return new Resultat(Controle.SUSPECT,
                    "Rendement trop faible : perte ou huile non déclarée possible");
        }
        return new Resultat(Controle.NORMAL, null);
    }

    public record Resultat(Controle controle, String motif) {
    }
}
