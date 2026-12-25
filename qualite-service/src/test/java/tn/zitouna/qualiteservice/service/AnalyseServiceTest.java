package tn.zitouna.qualiteservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.ApplicationEventPublisher;
import tn.zitouna.qualiteservice.client.LotHuileDto;
import tn.zitouna.qualiteservice.client.LotOlivesDto;
import tn.zitouna.qualiteservice.client.RecolteClient;
import tn.zitouna.qualiteservice.client.TriturationClient;
import tn.zitouna.qualiteservice.dto.AnalyseRequest;
import tn.zitouna.qualiteservice.dto.AnalyseResponse;
import tn.zitouna.qualiteservice.entity.Analyse;
import tn.zitouna.qualiteservice.exception.ConflitException;
import tn.zitouna.qualiteservice.messaging.AnalyseValideeEvent;
import tn.zitouna.qualiteservice.repository.AnalyseRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/** Les autres services et la base sont simulés : seule la décision est testée. */
class AnalyseServiceTest {

    private final AnalyseRepository analyseRepository = mock(AnalyseRepository.class);
    private final TriturationClient triturationClient = mock(TriturationClient.class);
    private final RecolteClient recolteClient = mock(RecolteClient.class);
    private final ApplicationEventPublisher eventPublisher = mock(ApplicationEventPublisher.class);

    private final AnalyseService service = new AnalyseService(analyseRepository, triturationClient,
            recolteClient, new ClassementHuile(new BigDecimal("0.8"), new BigDecimal("2.0")),
            eventPublisher);

    @BeforeEach
    void preparer() {
        when(recolteClient.trouverLot(10L)).thenReturn(new LotOlivesDto(10L, "LOT-TEST", "CHEMLALI",
                LocalDate.of(2026, 12, 20),
                new LotOlivesDto.VergerDto("Verger", "Sousse", "Hedi", "hedi@example.com")));
        when(analyseRepository.save(any(Analyse.class))).thenAnswer(appel -> appel.getArgument(0));
    }

    @Test
    void uneHuileConformeEstCertifieeEtAnnoncee() {
        lotHuile("NORMAL", null);

        AnalyseResponse resultat = service.analyser(demande("0.5"));

        assertThat(resultat.certifie()).isTrue();
        assertThat(resultat.numeroCertificat()).startsWith("CERT-2026-");
        assertThat(messagePublie().certifie()).isTrue();
    }

    @Test
    void unLotSuspectNEstJamaisCertifie() {
        lotHuile("SUSPECT", "Rendement trop élevé");

        AnalyseResponse resultat = service.analyser(demande("0.5"));

        assertThat(resultat.certifie()).isFalse();
        assertThat(resultat.motifRefus()).isEqualTo("Rendement trop élevé");
        assertThat(messagePublie().certifie()).isFalse();
    }

    @Test
    void unLotNePeutPasEtreAnalyseDeuxFois() {
        when(analyseRepository.existsByLotHuileId(1L)).thenReturn(true);

        assertThatThrownBy(() -> service.analyser(demande("0.5"))).isInstanceOf(ConflitException.class);
        verifyNoInteractions(eventPublisher);
    }

    private void lotHuile(String controle, String motif) {
        when(triturationClient.trouverLotHuile(1L)).thenReturn(new LotHuileDto(1L, "HUILE-TEST",
                new BigDecimal("100"), controle, motif, 10L, "Moulin", LocalDate.of(2026, 12, 22)));
    }

    private AnalyseRequest demande(String acidite) {
        return new AnalyseRequest(1L, new BigDecimal(acidite), "Amira", LocalDate.of(2026, 12, 24));
    }

    private AnalyseValideeEvent messagePublie() {
        ArgumentCaptor<AnalyseValideeEvent> captor = ArgumentCaptor.forClass(AnalyseValideeEvent.class);
        verify(eventPublisher).publishEvent(captor.capture());
        return captor.getValue();
    }
}
