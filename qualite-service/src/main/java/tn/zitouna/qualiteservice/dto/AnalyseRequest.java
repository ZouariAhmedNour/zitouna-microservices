package tn.zitouna.qualiteservice.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/** La catégorie n'y est pas : elle est calculée par le serveur. */
public record AnalyseRequest(
        @NotNull Long lotHuileId,
        @NotNull @PositiveOrZero @DecimalMax("100") @Digits(integer = 3, fraction = 2) BigDecimal acidite,
        @NotBlank @Size(max = 100) String laborantin,
        @NotNull @PastOrPresent LocalDate dateAnalyse
) {
}
