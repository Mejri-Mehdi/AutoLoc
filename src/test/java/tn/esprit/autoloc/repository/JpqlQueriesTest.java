package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class JpqlQueriesTest {

    @Autowired
    private IVehiculeRepository vehiculeRepository;

    @Autowired
    private IAgenceRepository agenceRepository;

    @Autowired
    private IEquipementRepository equipementRepository;

    @Autowired
    private IClientRepository clientRepository;

    @Autowired
    private IReservationRepository reservationRepository;

    @Autowired
    private IContratRepository contratRepository;

    @Test
    @Transactional
    @DisplayName("JPQL Vehicule - Par agence, statut+tarifMax, équipement (JOIN) et UPDATE statut")
    void testVehiculeJpqlQueries() {
        Agence agence = new Agence();
        agence.setNom("Agence Tunis");
        agence.setVille("Tunis");
        agence = agenceRepository.save(agence);

        Equipement siegeBebe = new Equipement();
        siegeBebe.setLibelle("Siège bébé");
        siegeBebe = equipementRepository.save(siegeBebe);

        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("245-TN-9999");
        vehicule.setMarque("Renault");
        vehicule.setModele("Clio 5");
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setTarifJournalier(new BigDecimal("85.00"));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehicule.setAgence(agence);
        vehicule.setEquipements(new ArrayList<>(List.of(siegeBebe)));
        final Vehicule savedVehicule = vehiculeRepository.save(vehicule);
        final Long vehiculeId = savedVehicule.getIdVehicule();

        List<Vehicule> byAgence = vehiculeRepository.getVehiculesByAgence(agence.getIdAgence());
        assertFalse(byAgence.isEmpty());

        List<Vehicule> byStatutAndTarif = vehiculeRepository.findVehiculesParStatutEtTarifMax(
                StatutVehicule.DISPONIBLE, new BigDecimal("100.00"));
        assertTrue(byStatutAndTarif.stream().anyMatch(v -> v.getIdVehicule().equals(vehiculeId)));

        List<Vehicule> byEquipement = vehiculeRepository.findVehiculesByEquipement("bébé");
        assertTrue(byEquipement.stream().anyMatch(v -> v.getIdVehicule().equals(vehiculeId)));

        int updatedRows = vehiculeRepository.updateStatutVehicule(vehiculeId, StatutVehicule.MAINTENANCE);
        assertEquals(1, updatedRows);
    }

    @Test
    @Transactional
    @DisplayName("JPQL Reservation & Contrat - Par client, COUNT par statut, SUM chiffre d'affaires")
    void testReservationAndContratJpqlQueries() {
        Client client = new Client();
        client.setNom("Trabelsi");
        client.setPrenom("Sami");
        client.setEmail("sami.trabelsi@example.com");
        client = clientRepository.save(client);

        Reservation reservation = new Reservation();
        reservation.setDateDebut(LocalDate.of(2026, 12, 10));
        reservation.setDateFin(LocalDate.of(2026, 12, 15));
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setClient(client);
        reservation = reservationRepository.save(reservation);

        List<Reservation> resClient = reservationRepository.findReservationsByClient(client.getIdClient());
        assertEquals(1, resClient.size());

        Long countConfirmees = reservationRepository.countReservationsByStatut(StatutReservation.CONFIRMEE);
        assertTrue(countConfirmees >= 1);

        Contrat contrat = new Contrat();
        contrat.setDateSignature(LocalDate.of(2026, 12, 9));
        contrat.setMontantTotal(new BigDecimal("450.00"));
        contrat.setValide(true);
        final Contrat savedContrat = contratRepository.save(contrat);
        final Long contratId = savedContrat.getIdContrat();

        BigDecimal caTotal = contratRepository.getChiffreAffairesTotal();
        assertTrue(caTotal.compareTo(new BigDecimal("450.00")) >= 0);

        List<Contrat> contrats = contratRepository.findContratsByValideAndMontantMin(true, new BigDecimal("400.00"));
        assertTrue(contrats.stream().anyMatch(c -> c.getIdContrat().equals(contratId)));
    }
}
