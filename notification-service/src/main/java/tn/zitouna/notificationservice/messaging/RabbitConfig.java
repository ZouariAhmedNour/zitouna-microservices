package tn.zitouna.notificationservice.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Déclare la file de Notification : elle reçoit sa propre copie de chaque message. */
@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "zitouna.exchange";
    public static final String CLE_ANALYSE_VALIDEE = "analyse.validee";
    public static final String FILE = "notification.analyse-validee";
    public static final String FILE_ERREURS = "notification.analyse-validee.erreurs";

    @Bean
    public TopicExchange zitounaExchange() {
        return new TopicExchange(EXCHANGE);
    }

    /** Un message rejeté est déplacé dans la file d'erreurs. */
    @Bean
    public Queue fileAnalyseValidee() {
        return QueueBuilder.durable(FILE)
                .deadLetterExchange("")
                .deadLetterRoutingKey(FILE_ERREURS)
                .build();
    }

    @Bean
    public Queue fileErreurs() {
        return QueueBuilder.durable(FILE_ERREURS).build();
    }

    @Bean
    public Binding liaisonAnalyseValidee(Queue fileAnalyseValidee, TopicExchange zitounaExchange) {
        return BindingBuilder.bind(fileAnalyseValidee).to(zitounaExchange).with(CLE_ANALYSE_VALIDEE);
    }

    /** Les messages sont échangés en JSON. */
    @Bean
    public JacksonJsonMessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
