package tn.zitouna.recolteservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import tn.zitouna.recolteservice.exception.ConflitException;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Quantité d'olives récoltée dans un verger à une date donnée. */
@Entity
@Table(name = "lots_olives")
public class LotOlives {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Variete variete;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal quantiteKg;

    @Column(nullable = false)
    private LocalDate dateRecolte;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutLot statut;

    /** Un verger produit plusieurs lots, un lot vient d'un seul verger. */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "verger_id")
    private Verger verger;

    /** Constructeur vide exigé par JPA. */
    protected LotOlives() {
    }

    /** Un nouveau lot commence toujours au statut RECOLTE. */
    public LotOlives(String code, Variete variete, BigDecimal quantiteKg,
                     LocalDate dateRecolte, Verger verger) {
        this.code = code;
        this.variete = variete;
        this.quantiteKg = quantiteKg;
        this.dateRecolte = dateRecolte;
        this.verger = verger;
        this.statut = StatutLot.RECOLTE;
    }

    /** Un lot ne peut être pressé qu'une seule fois. */
    public void presser() {
        if (statut != StatutLot.RECOLTE) {
            throw new ConflitException("Le lot " + code + " n'est plus disponible : " + statut);
        }
        this.statut = StatutLot.PRESSE;
    }

    /**
     * Termine le cycle de vie du lot après l'analyse de son huile.
     * Un message reçu deux fois est sans effet.
     */
    public void cloturer(boolean certifie) {
        if (statut == StatutLot.CERTIFIE || statut == StatutLot.DECLASSE) {
            return;
        }
        if (statut != StatutLot.PRESSE) {
            throw new ConflitException("Le lot " + code + " n'a pas encore été pressé");
        }
        this.statut = certifie ? StatutLot.CERTIFIE : StatutLot.DECLASSE;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public Variete getVariete() { return variete; }
    public BigDecimal getQuantiteKg() { return quantiteKg; }
    public LocalDate getDateRecolte() { return dateRecolte; }
    public StatutLot getStatut() { return statut; }
    public Verger getVerger() { return verger; }
}
