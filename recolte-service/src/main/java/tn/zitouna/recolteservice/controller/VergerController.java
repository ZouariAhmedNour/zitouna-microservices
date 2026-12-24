package tn.zitouna.recolteservice.controller;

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
import tn.zitouna.recolteservice.dto.VergerRequest;
import tn.zitouna.recolteservice.dto.VergerResponse;
import tn.zitouna.recolteservice.service.VergerService;

import java.util.List;

@RestController
@RequestMapping("/api/vergers")
@Tag(name = "Vergers")
public class VergerController {

    private final VergerService vergerService;

    public VergerController(VergerService vergerService) {
        this.vergerService = vergerService;
    }

    @GetMapping
    @Operation(summary = "Lister les vergers")
    public List<VergerResponse> lister() {
        return vergerService.lister();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Afficher un verger")
    public VergerResponse trouver(@PathVariable Long id) {
        return vergerService.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Ajouter un verger")
    public VergerResponse creer(@Valid @RequestBody VergerRequest request) {
        return vergerService.creer(request);
    }
}
