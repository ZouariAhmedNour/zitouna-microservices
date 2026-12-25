package tn.zitouna.qualiteservice.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Analyse en laboratoire d'un lot d'huile. */
@Entity
@Table(name = "analyses")
public class Analyse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Référence vers le lot d'huile géré par le service Trituration. */
    @Column(nullable = false, unique = true)
    private Long lotHuileId;

    @Column(nullable = false, length = 30)
    private String codeLotHuile;

    /** Référence vers le lot d'olives géré par le service Récolte. */
    @Column(nullable = false)
    private Long lotOlivesId;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal acidite;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Categorie categorie;

    /** Vide si l'huile est conforme. */
    @Column(length = 255)
    private String motifRefus;

    @Column(nullable = false, length = 100)
    private String laborantin;

    @Column(nullable = false)
    private LocalDate dateAnalyse;

    /** Présent seulement si l'huile est conforme. */
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "certificat_id")
    private Certificat certificat;

    /** Constructeur vide exigé par JPA. */
    protected Analyse() {
    }

    public Analyse(Long lotHuileId, String codeLotHuile, Long lotOlivesId, BigDecimal acidite,
                   Categorie categorie, String motifRefus, String laborantin,
                   LocalDate dateAnalyse, Certificat certificat) {
        this.lotHuileId = lotHuileId;
        this.codeLotHuile = codeLotHuile;
        this.lotOlivesId = lotOlivesId;
        this.acidite = acidite;
        this.categorie = categorie;
        this.motifRefus = motifRefus;
        this.laborantin = laborantin;
        this.dateAnalyse = dateAnalyse;
        this.certificat = certificat;
    }

    public Long getId() { return id; }
    public Long getLotHuileId() { return lotHuileId; }
    public String getCodeLotHuile() { return codeLotHuile; }
    public Long getLotOlivesId() { return lotOlivesId; }
    public BigDecimal getAcidite() { return acidite; }
    public Categorie getCategorie() { return categorie; }
    public String getMotifRefus() { return motifRefus; }
    public String getLaborantin() { return laborantin; }
    public LocalDate getDateAnalyse() { return dateAnalyse; }
    public Certificat getCertificat() { return certificat; }
}
