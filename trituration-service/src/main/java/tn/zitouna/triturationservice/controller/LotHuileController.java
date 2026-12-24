package tn.zitouna.triturationservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.zitouna.triturationservice.dto.LotHuileResponse;
import tn.zitouna.triturationservice.dto.PressageRequest;
import tn.zitouna.triturationservice.service.LotHuileService;

import java.util.List;

@RestController
@RequestMapping("/api/lots-huile")
@Tag(name = "Lots d'huile")
public class LotHuileController {

    private final LotHuileService lotHuileService;

    public LotHuileController(LotHuileService lotHuileService) {
        this.lotHuileService = lotHuileService;
    }

    @GetMapping
    @Operation(summary = "Lister les lots d'huile")
    public List<LotHuileResponse> lister() {
        return lotHuileService.lister();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Afficher un lot d'huile")
    public LotHuileResponse trouver(@PathVariable Long id) {
        return lotHuileService.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Presser un lot d'olives")
    public LotHuileResponse presser(@Valid @RequestBody PressageRequest request) {
        return lotHuileService.presser(request);
    }
}
