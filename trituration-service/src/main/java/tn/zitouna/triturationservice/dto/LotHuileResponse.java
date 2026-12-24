package tn.zitouna.triturationservice.dto;

import tn.zitouna.triturationservice.entity.Controle;
import tn.zitouna.triturationservice.entity.LotHuile;
import tn.zitouna.triturationservice.entity.Pressage;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Lot d'huile renvoyé par l'API, avec les informations de son pressage. */
public record LotHuileResponse(
        Long id,
        String code,
        BigDecimal volumeLitres,
        BigDecimal rendement,
        Controle controle,
        String motifControle,
        Long lotOlivesId,
        String codeLotOlives,
        BigDecimal quantiteOlivesKg,
        String moulin,
        LocalDate datePressage
) {

    /** Convertit l'entité en DTO. */
    public static LotHuileResponse depuis(LotHuile lot) {
        Pressage pressage = lot.getPressage();
        return new LotHuileResponse(lot.getId(), lot.getCode(), lot.getVolumeLitres(),
                lot.getRendement(), lot.getControle(), lot.getMotifControle(),
                pressage.getLotOlivesId(), pressage.getCodeLotOlives(),
                pressage.getQuantiteOlivesKg(), pressage.getMoulin(),
                pressage.getDatePressage());
    }
}
