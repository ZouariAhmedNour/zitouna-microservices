package tn.zitouna.triturationservice.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.zitouna.triturationservice.entity.LotHuile;

import java.util.List;

public interface LotHuileRepository extends JpaRepository<LotHuile, Long> {

    /** Charge les lots d'huile et leur pressage en une seule requête SQL. */
    @Override
    @EntityGraph(attributePaths = "pressage")
    List<LotHuile> findAll();
}
