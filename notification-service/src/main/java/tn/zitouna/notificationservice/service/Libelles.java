package tn.zitouna.notificationservice.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/** Met les valeurs techniques en forme pour les lecteurs. */
final class Libelles {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Libelles() {
    }

    static String categorie(String categorie) {
        return switch (categorie) {
            case "EXTRA_VIERGE" -> "Huile d'olive extra vierge";
            case "VIERGE" -> "Huile d'olive vierge";
            default -> "Huile déclassée";
        };
    }

    /** CHEMLALI devient Chemlali. */
    static String variete(String variete) {
        return variete.charAt(0) + variete.substring(1).toLowerCase();
    }

    static String date(LocalDate date) {
        return date.format(DATE);
    }

    /** Nombre à la française : 0.50 devient 0,5. */
    static String nombre(BigDecimal nombre) {
        return nombre.stripTrailingZeros().toPlainString().replace('.', ',');
    }
}
