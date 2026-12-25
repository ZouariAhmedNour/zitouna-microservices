package tn.zitouna.recolteservice.messaging;

/**
 * Message publié par le service Qualité.
 * Seuls les champs utiles à Récolte sont lus, les autres sont ignorés.
 */
public record AnalyseValideeEvent(Long lotOlivesId, boolean certifie) {
}
