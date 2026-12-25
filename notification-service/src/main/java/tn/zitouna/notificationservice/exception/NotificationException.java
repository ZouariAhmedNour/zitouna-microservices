package tn.zitouna.notificationservice.exception;

/** Levée quand le certificat ou l'email n'a pas pu être créé. */
public class NotificationException extends RuntimeException {

    public NotificationException(String message, Throwable cause) {
        super(message, cause);
    }
}
