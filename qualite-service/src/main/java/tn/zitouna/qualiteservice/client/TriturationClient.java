package tn.zitouna.qualiteservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "trituration-service")
public interface TriturationClient {

    @GetMapping("/api/lots-huile/{id}")
    LotHuileDto trouverLotHuile(@PathVariable("id") Long id);
}
