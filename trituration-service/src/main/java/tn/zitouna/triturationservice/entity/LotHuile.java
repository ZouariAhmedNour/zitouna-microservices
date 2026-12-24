package tn.zitouna.triturationservice.entity;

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

/** Huile obtenue après un pressage. */
@Entity
@Table(name = "lots_huile")
public class LotHuile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal volumeLitres;

    /** Masse d'huile obtenue par rapport à la masse d'olives, en %. */
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal rendement;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Controle controle;

    @Column(length = 255)
    private String motifControle;

    /** Un pressage produit un seul lot d'huile. Il est enregistré avec lui. */
    @OneToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "pressage_id")
    private Pressage pressage;

    /** Constructeur vide exigé par JPA. */
    protected LotHuile() {
    }

    public LotHuile(String code, BigDecimal volumeLitres, BigDecimal rendement,
                    Controle controle, String motifControle, Pressage pressage) {
        this.code = code;
        this.volumeLitres = volumeLitres;
        this.rendement = rendement;
        this.controle = controle;
        this.motifControle = motifControle;
        this.pressage = pressage;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public BigDecimal getVolumeLitres() { return volumeLitres; }
    public BigDecimal getRendement() { return rendement; }
    public Controle getControle() { return controle; }
    public String getMotifControle() { return motifControle; }
    public Pressage getPressage() { return pressage; }
}
