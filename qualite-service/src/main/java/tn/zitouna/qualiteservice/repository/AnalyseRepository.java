package tn.zitouna.qualiteservice.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.zitouna.qualiteservice.entity.Analyse;

import java.util.List;

public interface AnalyseRepository extends JpaRepository<Analyse, Long> {

    boolean existsByLotHuileId(Long lotHuileId);

    /** Charge les analyses et leur certificat en une seule requête SQL. */
    @Override
    @EntityGraph(attributePaths = "certificat")
    List<Analyse> findAll();
}
