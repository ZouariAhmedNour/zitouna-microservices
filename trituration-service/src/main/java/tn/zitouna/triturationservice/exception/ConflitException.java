package tn.zitouna.triturationservice.exception;

/** Levée quand le pressage est impossible. */
public class ConflitException extends RuntimeException {

    public ConflitException(String message) {
        super(message);
    }
}
