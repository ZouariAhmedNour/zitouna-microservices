package tn.zitouna.qualiteservice.controller;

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
import tn.zitouna.qualiteservice.dto.AnalyseRequest;
import tn.zitouna.qualiteservice.dto.AnalyseResponse;
import tn.zitouna.qualiteservice.service.AnalyseService;

import java.util.List;

@RestController
@RequestMapping("/api/analyses")
@Tag(name = "Analyses")
public class AnalyseController {

    private final AnalyseService analyseService;

    public AnalyseController(AnalyseService analyseService) {
        this.analyseService = analyseService;
    }

    @GetMapping
    @Operation(summary = "Lister les analyses")
    public List<AnalyseResponse> lister() {
        return analyseService.lister();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Afficher une analyse")
    public AnalyseResponse trouver(@PathVariable Long id) {
        return analyseService.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Analyser un lot d'huile")
    public AnalyseResponse analyser(@Valid @RequestBody AnalyseRequest request) {
        return analyseService.analyser(request);
    }
}
