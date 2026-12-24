package tn.zitouna.recolteservice.exception;

/** Levée quand un verger ou un lot demandé n'existe pas. */
public class RessourceIntrouvableException extends RuntimeException {

    public RessourceIntrouvableException(String message) {
        super(message);
    }
}
