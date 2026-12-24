package tn.zitouna.recolteservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/** Données reçues pour créer un verger. */
public record VergerRequest(
        @NotBlank @Size(max = 100) String nom,
        @NotBlank @Size(max = 100) String region,
        @NotNull @Positive BigDecimal superficieHectares,
        @NotBlank @Size(max = 100) String nomProducteur,
        @NotBlank @Email @Size(max = 150) String emailProducteur
) {
}
