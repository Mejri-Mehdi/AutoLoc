package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByMarque(String marque);

    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT v FROM Vehicule v WHERE v.statut = :statut AND v.tarifJournalier <= :tarifMax ORDER BY v.tarifJournalier ASC")
    List<Vehicule> findVehiculesParStatutEtTarifMax(
            @Param("statut") StatutVehicule statut,
            @Param("tarifMax") BigDecimal tarifMax
    );

    @Query("SELECT v FROM Vehicule v JOIN v.equipements e WHERE LOWER(e.libelle) LIKE LOWER(CONCAT('%', :libelle, '%'))")
    List<Vehicule> findVehiculesByEquipement(@Param("libelle") String libelle);

    @Modifying
    @Transactional
    @Query("UPDATE Vehicule v SET v.statut = :statut WHERE v.idVehicule = :idVehicule")
    int updateStatutVehicule(@Param("idVehicule") Long idVehicule, @Param("statut") StatutVehicule statut);
}
