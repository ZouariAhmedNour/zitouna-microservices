package tn.zitouna.triturationservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

/** L'adresse de recolte-service est trouvée automatiquement dans Eureka. */
@FeignClient(name = "recolte-service")
public interface RecolteClient {

    @GetMapping("/api/lots/{id}")
    LotOlivesDto trouverLot(@PathVariable("id") Long id);

    @PutMapping("/api/lots/{id}/presser")
    LotOlivesDto presserLot(@PathVariable("id") Long id);
}
