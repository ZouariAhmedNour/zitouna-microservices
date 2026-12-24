package tn.zitouna.triturationservice.exception;

/** Levée quand un lot d'huile demandé n'existe pas. */
public class RessourceIntrouvableException extends RuntimeException {

    public RessourceIntrouvableException(String message) {
        super(message);
    }
}
