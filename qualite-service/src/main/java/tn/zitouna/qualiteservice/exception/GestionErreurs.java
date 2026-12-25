package tn.zitouna.qualiteservice.exception;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/** Transforme les exceptions en réponses HTTP claires. */
@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler(RessourceIntrouvableException.class)
    public ProblemDetail introuvable(RessourceIntrouvableException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(ConflitException.class)
    public ProblemDetail conflit(ConflitException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    /** Traduit les erreurs renvoyées par Trituration ou Récolte. */
    @ExceptionHandler(FeignException.class)
    public ProblemDetail erreurServiceDistant(FeignException e) {
        if (e.status() == 404) {
            return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                    "Ce lot d'huile, ou son lot d'olives, n'existe pas");
        }
        return ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE,
                "Un service nécessaire est indisponible, réessayez plus tard");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail donneesInvalides(MethodArgumentNotValidException e) {
        Map<String, String> champs = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(erreur -> champs.put(erreur.getField(), erreur.getDefaultMessage()));

        ProblemDetail probleme =
                ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Données invalides");
        probleme.setProperty("champs", champs);
        return probleme;
    }
}
