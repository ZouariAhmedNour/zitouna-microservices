package tn.zitouna.qualiteservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

/** Certificat délivré à une huile conforme. */
@Entity
@Table(name = "certificats")
public class Certificat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String numero;

    @Column(nullable = false)
    private LocalDate dateEmission;

    /** Vide pour les certificats créés avant l'ajout de la page publique. */
    @Embedded
    private OrigineHuile origine;

    /** Constructeur vide exigé par JPA. */
    protected Certificat() {
    }

    public Certificat(String numero, LocalDate dateEmission, OrigineHuile origine) {
        this.numero = numero;
        this.dateEmission = dateEmission;
        this.origine = origine;
    }

    public Long getId() { return id; }
    public String getNumero() { return numero; }
    public LocalDate getDateEmission() { return dateEmission; }
    public OrigineHuile getOrigine() { return origine; }
}
