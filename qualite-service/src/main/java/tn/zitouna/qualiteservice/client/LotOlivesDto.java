package tn.zitouna.qualiteservice.client;

import java.time.LocalDate;

/** Origine du lot : olives, verger et producteur. */
public record LotOlivesDto(Long id, String code, String variete, LocalDate dateRecolte, VergerDto verger) {

    public record VergerDto(String nom, String region, String nomProducteur, String emailProducteur) {
    }
}
