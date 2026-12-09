package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    @Query("SELECT COALESCE(SUM(c.montantTotal), 0) FROM Contrat c WHERE c.valide = true")
    BigDecimal getChiffreAffairesTotal();

    @Query("SELECT c FROM Contrat c WHERE c.valide = :valide AND c.montantTotal >= :montantMin ORDER BY c.dateSignature DESC")
    List<Contrat> findContratsByValideAndMontantMin(
            @Param("valide") boolean valide,
            @Param("montantMin") BigDecimal montantMin
    );
}
