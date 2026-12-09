package tn.esprit.autoloc.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient ORDER BY r.dateDebut DESC")
    List<Reservation> findReservationsByClient(@Param("idClient") Long idClient);

    @Query("SELECT COUNT(r) FROM Reservation r WHERE r.statut = :statut")
    Long countReservationsByStatut(@Param("statut") StatutReservation statut);
}
