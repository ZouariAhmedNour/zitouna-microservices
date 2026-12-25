package tn.zitouna.qualiteservice.exception;

/** Levée quand l'analyse est impossible. */
public class ConflitException extends RuntimeException {

    public ConflitException(String message) {
        super(message);
    }
}
