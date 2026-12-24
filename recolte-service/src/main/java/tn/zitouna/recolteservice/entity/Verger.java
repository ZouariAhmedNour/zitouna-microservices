package tn.zitouna.recolteservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/** Parcelle d'oliviers appartenant à un producteur. */
@Entity
@Table(name = "vergers")
public class Verger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, length = 100)
    private String region;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal superficieHectares;

    @Column(nullable = false, length = 100)
    private String nomProducteur;

    @Column(nullable = false, length = 150)
    private String emailProducteur;

    /** Constructeur vide exigé par JPA. */
    protected Verger() {
    }

    public Verger(String nom, String region, BigDecimal superficieHectares,
                  String nomProducteur, String emailProducteur) {
        this.nom = nom;
        this.region = region;
        this.superficieHectares = superficieHectares;
        this.nomProducteur = nomProducteur;
        this.emailProducteur = emailProducteur;
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getRegion() { return region; }
    public BigDecimal getSuperficieHectares() { return superficieHectares; }
    public String getNomProducteur() { return nomProducteur; }
    public String getEmailProducteur() { return emailProducteur; }
}
