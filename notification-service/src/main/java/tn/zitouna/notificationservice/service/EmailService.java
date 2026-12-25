package tn.zitouna.notificationservice.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.util.HtmlUtils;
import tn.zitouna.notificationservice.exception.NotificationException;
import tn.zitouna.notificationservice.messaging.AnalyseValideeEvent;

/** Rédige et envoie les emails aux producteurs. */
@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private final String expediteur;

    public EmailService(JavaMailSender mailSender,
                        @Value("${zitouna.mail.expediteur}") String expediteur) {
        this.mailSender = mailSender;
        this.expediteur = expediteur;
    }

    public void envoyerCertificat(AnalyseValideeEvent event, byte[] pdf) {
        String corps = """
                <p>Bonjour %s,</p>
                <p>Votre lot d'olives <b>%s</b> a donné une huile conforme :
                <b>%s</b>, avec une acidité de %s %%.</p>
                <p>Vous trouverez le certificat <b>%s</b> en pièce jointe. Son QR code permet
                à vos clients de vérifier l'origine de l'huile.</p>
                <p>L'équipe Zitouna</p>
                """.formatted(texte(event.nomProducteur()), texte(event.codeLotOlives()),
                texte(Libelles.categorie(event.categorie())), Libelles.nombre(event.acidite()),
                texte(event.numeroCertificat()));
        envoyer(event.emailProducteur(), "Votre huile est certifiée : " + event.codeLotHuile(),
                corps, event.numeroCertificat() + ".pdf", pdf);
    }

    public void envoyerRefus(AnalyseValideeEvent event) {
        String corps = """
                <p>Bonjour %s,</p>
                <p>L'huile issue de votre lot d'olives <b>%s</b> n'a pas pu être certifiée.</p>
                <p><b>Motif :</b> %s.<br><b>Acidité mesurée :</b> %s %%.</p>
                <p>L'équipe Zitouna</p>
                """.formatted(texte(event.nomProducteur()), texte(event.codeLotOlives()),
                texte(event.motifRefus()), Libelles.nombre(event.acidite()));
        envoyer(event.emailProducteur(), "Résultat d'analyse : " + event.codeLotHuile(),
                corps, null, null);
    }

    private void envoyer(String destinataire, String sujet, String corps,
                         String nomFichier, byte[] fichier) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, fichier != null, "UTF-8");
            helper.setFrom(expediteur);
            helper.setTo(destinataire);
            helper.setSubject(sujet);
            helper.setText(corps, true);
            if (fichier != null) {
                helper.addAttachment(nomFichier, new ByteArrayResource(fichier), "application/pdf");
            }
            mailSender.send(message);
        } catch (MessagingException e) {
            throw new NotificationException("Création de l'email impossible", e);
        }
    }

    /** Protège l'email : un nom contenant du HTML est affiché comme du texte. */
    private String texte(String valeur) {
        return HtmlUtils.htmlEscape(valeur, "UTF-8");
    }
}
