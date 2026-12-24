package tn.zitouna.recolteservice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.zitouna.recolteservice.dto.VergerRequest;
import tn.zitouna.recolteservice.dto.VergerResponse;
import tn.zitouna.recolteservice.exception.RessourceIntrouvableException;
import tn.zitouna.recolteservice.mapper.RecolteMapper;
import tn.zitouna.recolteservice.repository.VergerRepository;

import java.util.List;

/** Logique métier des vergers. */
@Service
@Transactional(readOnly = true)
public class VergerService {

    private final VergerRepository vergerRepository;
    private final RecolteMapper mapper;

    public VergerService(VergerRepository vergerRepository, RecolteMapper mapper) {
        this.vergerRepository = vergerRepository;
        this.mapper = mapper;
    }

    public List<VergerResponse> lister() {
        return vergerRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    public VergerResponse trouver(Long id) {
        return vergerRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RessourceIntrouvableException("Verger introuvable : " + id));
    }

    @Transactional
    public VergerResponse creer(VergerRequest request) {
        return mapper.toResponse(vergerRepository.save(mapper.toEntity(request)));
    }
}
