package tn.zitouna.recolteservice.entity;

import org.junit.jupiter.api.Test;
import tn.zitouna.recolteservice.exception.ConflitException;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LotOlivesTest {

    private final LotOlives lot = new LotOlives("LOT-TEST", Variete.CHEMLALI,
            new BigDecimal("500"), LocalDate.of(2026, 12, 20), null);

    @Test
    void unLotPresseEtConformeEstCertifie() {
        assertThat(lot.getStatut()).isEqualTo(StatutLot.RECOLTE);

        lot.presser();
        assertThat(lot.getStatut()).isEqualTo(StatutLot.PRESSE);

        lot.cloturer(true);
        assertThat(lot.getStatut()).isEqualTo(StatutLot.CERTIFIE);
    }

    @Test
    void unLotNePeutPasEtrePresseDeuxFois() {
        lot.presser();

        assertThatThrownBy(lot::presser).isInstanceOf(ConflitException.class);
    }

    @Test
    void unLotNonPresseNePeutPasEtreCloture() {
        assertThatThrownBy(() -> lot.cloturer(true)).isInstanceOf(ConflitException.class);
    }

    @Test
    void unMessageRecuDeuxFoisNeChangeRien() {
        lot.presser();
        lot.cloturer(false);
        lot.cloturer(true);

        assertThat(lot.getStatut()).isEqualTo(StatutLot.DECLASSE);
    }
}
