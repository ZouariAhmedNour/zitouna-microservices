package tn.zitouna.recolteservice.exception;

/** Levée quand une action est impossible dans l'état actuel du lot. */
public class ConflitException extends RuntimeException {

    public ConflitException(String message) {
        super(message);
    }
}
