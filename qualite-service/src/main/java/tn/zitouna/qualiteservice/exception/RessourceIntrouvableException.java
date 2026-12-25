package tn.zitouna.qualiteservice.exception;

/** Levée quand une analyse demandée n'existe pas. */
public class RessourceIntrouvableException extends RuntimeException {

    public RessourceIntrouvableException(String message) {
        super(message);
    }
}
