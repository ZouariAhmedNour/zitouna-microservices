package tn.zitouna.recolteservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import tn.zitouna.recolteservice.entity.Variete;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Le code et le statut n'y sont pas : c'est le serveur qui les fixe. */
public record LotRequest(
        @NotNull Long vergerId,
        @NotNull Variete variete,
        @NotNull @Positive BigDecimal quantiteKg,
        @NotNull @PastOrPresent LocalDate dateRecolte
) {
}
