package tn.zitouna.qualiteservice.entity;

import jakarta.persistence.Embeddable;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Origine de l'huile au moment de la certification.
 * Un certificat ne doit plus changer, même si les données des autres services évoluent.
 */
@Embeddable
public record OrigineHuile(
        String nomProducteur,
        String nomVerger,
        String region,
        String variete,
        LocalDate dateRecolte,
        String moulin,
        LocalDate datePressage,
        BigDecimal volumeLitres
) {
}
