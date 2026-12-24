package tn.zitouna.triturationservice.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/** La quantité d'olives n'y est pas : elle vient du service Récolte. */
public record PressageRequest(
        @NotNull Long lotOlivesId,
        @NotBlank @Size(max = 100) String moulin,
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal volumeLitres,
        @NotNull @PastOrPresent LocalDate datePressage
) {
}
