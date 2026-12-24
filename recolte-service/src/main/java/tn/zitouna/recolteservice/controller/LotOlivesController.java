package tn.zitouna.recolteservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.zitouna.recolteservice.dto.LotRequest;
import tn.zitouna.recolteservice.dto.LotResponse;
import tn.zitouna.recolteservice.service.LotOlivesService;

import java.util.List;

@RestController
@RequestMapping("/api/lots")
@Tag(name = "Lots d'olives")
public class LotOlivesController {

    private final LotOlivesService lotService;

    public LotOlivesController(LotOlivesService lotService) {
        this.lotService = lotService;
    }

    @GetMapping
    @Operation(summary = "Lister les lots")
    public List<LotResponse> lister() {
        return lotService.lister();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Afficher un lot")
    public LotResponse trouver(@PathVariable Long id) {
        return lotService.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Déclarer un lot récolté")
    public LotResponse creer(@Valid @RequestBody LotRequest request) {
        return lotService.creer(request);
    }

    @PutMapping("/{id}/presser")
    @Operation(summary = "Marquer un lot comme pressé (appelé par Trituration)")
    public LotResponse presser(@PathVariable Long id) {
        return lotService.presser(id);
    }
}
