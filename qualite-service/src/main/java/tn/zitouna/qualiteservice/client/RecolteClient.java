package tn.zitouna.qualiteservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "recolte-service")
public interface RecolteClient {

    @GetMapping("/api/lots/{id}")
    LotOlivesDto trouverLot(@PathVariable("id") Long id);
}
