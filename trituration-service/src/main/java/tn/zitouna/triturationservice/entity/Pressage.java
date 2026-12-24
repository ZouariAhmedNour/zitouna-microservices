package tn.zitouna.triturationservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Opération de pressage d'un lot d'olives dans un moulin. */
@Entity
@Table(name = "pressages")
public class Pressage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Référence vers le lot d'olives géré par le service Récolte. */
    @Column(nullable = false, unique = true)
    private Long lotOlivesId;

    @Column(nullable = false, length = 30)
    private String codeLotOlives;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal quantiteOlivesKg;

    @Column(nullable = false, length = 100)
    private String moulin;

    @Column(nullable = false)
    private LocalDate datePressage;

    /** Constructeur vide exigé par JPA. */
    protected Pressage() {
    }

    public Pressage(Long lotOlivesId, String codeLotOlives, BigDecimal quantiteOlivesKg,
                    String moulin, LocalDate datePressage) {
        this.lotOlivesId = lotOlivesId;
        this.codeLotOlives = codeLotOlives;
        this.quantiteOlivesKg = quantiteOlivesKg;
        this.moulin = moulin;
        this.datePressage = datePressage;
    }

    public Long getId() { return id; }
    public Long getLotOlivesId() { return lotOlivesId; }
    public String getCodeLotOlives() { return codeLotOlives; }
    public BigDecimal getQuantiteOlivesKg() { return quantiteOlivesKg; }
    public String getMoulin() { return moulin; }
    public LocalDate getDatePressage() { return datePressage; }
}
