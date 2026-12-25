package tn.zitouna.notificationservice.service;

import org.openpdf.text.Document;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.FontFactory;
import org.openpdf.text.Image;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.Rectangle;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tn.zitouna.notificationservice.exception.NotificationException;
import tn.zitouna.notificationservice.messaging.AnalyseValideeEvent;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

/** Crée le certificat PDF avec son QR code de traçabilité. */
@Service
public class CertificatPdfService {

    private static final Color VERT_OLIVE = new Color(85, 107, 47);
    private static final Color GRIS = new Color(110, 110, 110);

    private final QrCodeService qrCodeService;
    private final String publicUrl;

    public CertificatPdfService(QrCodeService qrCodeService,
                                @Value("${zitouna.public-url}") String publicUrl) {
        this.qrCodeService = qrCodeService;
        this.publicUrl = publicUrl;
    }

    public byte[] generer(AnalyseValideeEvent event) {
        try {
            ByteArrayOutputStream sortie = new ByteArrayOutputStream();
            Document document = new Document(PageSize.A4, 60, 60, 60, 50);
            PdfWriter.getInstance(document, sortie);
            document.open();

            document.add(ligne("ZITOUNA", 14, Font.BOLD, GRIS, 6));
            document.add(ligne("Certificat de qualité", 28, Font.BOLD, VERT_OLIVE, 6));
            document.add(ligne("N° " + event.numeroCertificat(), 12, Font.NORMAL, GRIS, 26));
            document.add(ligne(Libelles.categorie(event.categorie()), 20, Font.BOLD, Color.BLACK, 24));

            document.add(tableau(event));

            Image qrCode = Image.getInstance(qrCodeService.generer(lienPublic(event)));
            qrCode.scaleAbsolute(150, 150);
            qrCode.setAlignment(Element.ALIGN_CENTER);
            qrCode.setSpacingBefore(24);
            document.add(qrCode);
            document.add(ligne("Scannez ce code pour voir l'origine de cette huile", 11,
                    Font.NORMAL, GRIS, 0));

            document.close();
            return sortie.toByteArray();
        } catch (Exception e) {
            throw new NotificationException(
                    "Création du certificat impossible : " + event.numeroCertificat(), e);
        }
    }

    /** Page publique du certificat, ouverte par le QR code. */
    private String lienPublic(AnalyseValideeEvent event) {
        return publicUrl + "/qualite-service/certificats/" + event.numeroCertificat();
    }

    private PdfPTable tableau(AnalyseValideeEvent event) {
        PdfPTable tableau = new PdfPTable(2);
        tableau.setWidthPercentage(90);
        ajouter(tableau, "Producteur", event.nomProducteur());
        ajouter(tableau, "Verger", event.nomVerger() + ", " + event.region());
        ajouter(tableau, "Variété d'olives", Libelles.variete(event.variete()));
        ajouter(tableau, "Lot d'olives", event.codeLotOlives());
        ajouter(tableau, "Lot d'huile", event.codeLotHuile());
        ajouter(tableau, "Volume", Libelles.nombre(event.volumeLitres()) + " litres");
        ajouter(tableau, "Acidité", Libelles.nombre(event.acidite()) + " %");
        ajouter(tableau, "Date d'analyse", Libelles.date(event.dateAnalyse()));
        return tableau;
    }

    private void ajouter(PdfPTable tableau, String libelle, String valeur) {
        tableau.addCell(cellule(libelle, Font.NORMAL, GRIS));
        tableau.addCell(cellule(valeur, Font.BOLD, Color.BLACK));
    }

    private PdfPCell cellule(String texte, int style, Color couleur) {
        PdfPCell cellule = new PdfPCell(new Phrase(texte, police(12, style, couleur)));
        cellule.setBorder(Rectangle.BOTTOM);
        cellule.setBorderColor(new Color(220, 220, 220));
        cellule.setPadding(8);
        return cellule;
    }

    private Paragraph ligne(String texte, int taille, int style, Color couleur, float espaceApres) {
        Paragraph paragraphe = new Paragraph(texte, police(taille, style, couleur));
        paragraphe.setAlignment(Element.ALIGN_CENTER);
        paragraphe.setLeading(taille * 1.3f);
        paragraphe.setSpacingAfter(espaceApres);
        return paragraphe;
    }

    private Font police(int taille, int style, Color couleur) {
        return FontFactory.getFont(FontFactory.HELVETICA, taille, style, couleur);
    }
}
