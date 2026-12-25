package tn.zitouna.qualiteservice.client;

/** Origine du lot : olives, verger et producteur. */
public record LotOlivesDto(Long id, String code, String variete, VergerDto verger) {

    public record VergerDto(String nom, String region, String nomProducteur, String emailProducteur) {
    }
}
