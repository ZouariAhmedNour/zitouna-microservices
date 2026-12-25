package tn.zitouna.qualiteservice.messaging;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Qualité connaît seulement l'exchange, pas les files :
 * on peut ajouter un consommateur sans modifier ce service.
 */
@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "zitouna.exchange";
    public static final String CLE_ANALYSE_VALIDEE = "analyse.validee";

    @Bean
    public TopicExchange zitounaExchange() {
        return new TopicExchange(EXCHANGE);
    }

    /** Les messages sont échangés en JSON. */
    @Bean
    public JacksonJsonMessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
