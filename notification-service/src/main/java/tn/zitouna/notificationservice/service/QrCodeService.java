package tn.zitouna.notificationservice.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.stereotype.Service;
import tn.zitouna.notificationservice.exception.NotificationException;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/** Génère l'image d'un QR code. */
@Service
public class QrCodeService {

    private static final int TAILLE = 400;

    public byte[] generer(String contenu) {
        try (ByteArrayOutputStream sortie = new ByteArrayOutputStream()) {
            BitMatrix matrice = new QRCodeWriter().encode(contenu, BarcodeFormat.QR_CODE,
                    TAILLE, TAILLE, Map.of(EncodeHintType.MARGIN, 1));
            MatrixToImageWriter.writeToStream(matrice, "PNG", sortie);
            return sortie.toByteArray();
        } catch (WriterException | IOException e) {
            throw new NotificationException("Création du QR code impossible", e);
        }
    }
}
