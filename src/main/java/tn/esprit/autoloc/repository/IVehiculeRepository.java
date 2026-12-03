package tn.esprit.autoloc.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByMarque(String marque);




    @Query("Select v From Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);


}
