package tn.zitouna.qualiteservice.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/** Producteur : envoie le message à RabbitMQ. */
@Component
public class AnalyseValideePublisher {

    private static final Logger log = LoggerFactory.getLogger(AnalyseValideePublisher.class);

    private final RabbitTemplate rabbitTemplate;

    public AnalyseValideePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /** Envoi après le commit : on n'annonce jamais une analyse qui n'est pas enregistrée. */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void publier(AnalyseValideeEvent event) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.CLE_ANALYSE_VALIDEE, event);
        log.info("Message publié pour le lot {}", event.codeLotHuile());
    }
}
