package tn.zitouna.triturationservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import tn.zitouna.triturationservice.entity.Controle;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class ControleRendementTest {

    private final ControleRendement controle =
            new ControleRendement(new BigDecimal("15"), new BigDecimal("25"));

    @Test
    void calculeLeRendementEnMasse() {
        BigDecimal rendement = controle.calculer(new BigDecimal("100"), new BigDecimal("500"));

        assertThat(rendement).isEqualByComparingTo("18.32");
    }

    @ParameterizedTest
    @CsvSource({"14.99, SUSPECT", "15, NORMAL", "18.32, NORMAL", "25, NORMAL", "25.01, SUSPECT"})
    void repereLesRendementsSuspects(BigDecimal rendement, Controle attendu) {
        assertThat(controle.evaluer(rendement).controle()).isEqualTo(attendu);
    }
}
