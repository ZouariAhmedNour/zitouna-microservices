package tn.zitouna.qualiteservice.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import tn.zitouna.qualiteservice.dto.CertificatPublic;
import tn.zitouna.qualiteservice.service.AnalyseService;

import java.util.Optional;

/** Page ouverte par le QR code. Elle est accessible sans compte. */
@Controller
public class PageCertificatController {

    private final AnalyseService analyseService;

    public PageCertificatController(AnalyseService analyseService) {
        this.analyseService = analyseService;
    }

    @GetMapping("/certificats/{numero}")
    public String afficher(@PathVariable String numero, Model model, HttpServletResponse response) {
        Optional<CertificatPublic> certificat = analyseService.trouverCertificat(numero);
        if (certificat.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            model.addAttribute("numero", numero);
            return "certificat-introuvable";
        }
        model.addAttribute("certificat", certificat.get());
        return "certificat";
    }
}
