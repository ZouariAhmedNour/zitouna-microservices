package tn.zitouna.qualiteservice.service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import tn.zitouna.qualiteservice.entity.Categorie;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class ClassementHuileTest {

    private final ClassementHuile classement =
            new ClassementHuile(new BigDecimal("0.8"), new BigDecimal("2.0"));

    @ParameterizedTest
    @CsvSource({"0.5, EXTRA_VIERGE", "0.8, EXTRA_VIERGE", "0.81, VIERGE", "2.0, VIERGE", "2.01, DECLASSEE"})
    void classeSelonLAcidite(BigDecimal acidite, Categorie attendue) {
        assertThat(classement.classer(acidite)).isEqualTo(attendue);
    }
}
