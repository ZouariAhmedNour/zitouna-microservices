package tn.zitouna.notificationservice.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tn.zitouna.notificationservice.service.CertificatPdfService;
import tn.zitouna.notificationservice.service.EmailService;

/** Consommateur : prévient le producteur du résultat de l'analyse. */
@Component
public class AnalyseValideeListener {

    private static final Logger log = LoggerFactory.getLogger(AnalyseValideeListener.class);

    private final CertificatPdfService certificatPdfService;
    private final EmailService emailService;

    public AnalyseValideeListener(CertificatPdfService certificatPdfService, EmailService emailService) {
        this.certificatPdfService = certificatPdfService;
        this.emailService = emailService;
    }

    /** Si le PDF ou l'envoi échoue, le message part dans la file d'erreurs. */
    @RabbitListener(queues = RabbitConfig.FILE)
    public void recevoir(AnalyseValideeEvent event) {
        if (event.certifie()) {
            emailService.envoyerCertificat(event, certificatPdfService.generer(event));
        } else {
            emailService.envoyerRefus(event);
        }
        log.info("Email envoyé pour le lot {} : certifié = {}", event.codeLotHuile(), event.certifie());
    }
}
