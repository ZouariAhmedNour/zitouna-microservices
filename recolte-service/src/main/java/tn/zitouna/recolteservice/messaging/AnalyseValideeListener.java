package tn.zitouna.recolteservice.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tn.zitouna.recolteservice.service.LotOlivesService;

/** Consommateur : met à jour le statut du lot quand son huile a été analysée. */
@Component
public class AnalyseValideeListener {

    private static final Logger log = LoggerFactory.getLogger(AnalyseValideeListener.class);

    private final LotOlivesService lotService;

    public AnalyseValideeListener(LotOlivesService lotService) {
        this.lotService = lotService;
    }

    @RabbitListener(queues = RabbitConfig.FILE)
    public void recevoir(AnalyseValideeEvent event) {
        log.info("Analyse reçue pour le lot {} : certifié = {}", event.lotOlivesId(), event.certifie());
        lotService.cloturer(event.lotOlivesId(), event.certifie());
    }
}
