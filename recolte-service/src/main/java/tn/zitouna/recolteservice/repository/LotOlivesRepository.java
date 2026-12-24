package tn.zitouna.recolteservice.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.zitouna.recolteservice.entity.LotOlives;

import java.util.List;

public interface LotOlivesRepository extends JpaRepository<LotOlives, Long> {

    /** Charge les lots et leur verger en une seule requête SQL. */
    @Override
    @EntityGraph(attributePaths = "verger")
    List<LotOlives> findAll();
}
