package tn.esprit.autoloc.web.controller;

import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Vehicule Controller", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping(value = {"/{idVehicule}/affecter/{idAgence}", "/{idVehicule}/affecter-agence/{idAgence}"})
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping(value = {"/{idVehicule}/equipements/{idEquipement}", "/{idVehicule}/affecter-equipement/{idEquipement}"})
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping(value = {"/{idVehicule}/equipements/{idEquipement}", "/{idVehicule}/desaffecter-equipement/{idEquipement}"})
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public Vehicule desaffecterEquipementPut(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/marque/{marque}")
    @Operation(
            summary = "Récupérer la liste des véhicules par marque",
            description = "Retourne tous les véhicules correspondant à la marque demandée"
    )




    public List<Vehicule> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }





    @GetMapping("/getvehiculeparagence/{idAgence}")
    @Operation(
            summary = "Récupérer la liste des véhicules par agence (JPQL)",
            description = "Retourne tous les véhicules correspondant à l'agence demandée"
    )
    public List<Vehicule> findbyAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/recherche-tarif")
    @Operation(
            summary = "Rechercher des véhicules par statut et tarif max (JPQL)",
            description = "Retourne les véhicules ayant le statut donné et un tarif journalier inférieur ou égal au tarif max"
    )
    public List<Vehicule> findByStatutAndTarifMax(
            @RequestParam StatutVehicule statut,
            @RequestParam BigDecimal tarifMax) {
        return vehiculeService.findVehiculesParStatutEtTarifMax(statut, tarifMax);
    }

    @GetMapping("/par-equipement/{libelle}")
    @Operation(
            summary = "Rechercher des véhicules par équipement (JPQL JOIN)",
            description = "Retourne les véhicules équipés d'un équipement donné (ex: Siège bébé)"
    )
    public List<Vehicule> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findVehiculesByEquipement(libelle);
    }

    @PutMapping("/{idVehicule}/statut/{statut}")
    @Operation(
            summary = "Mettre à jour le statut d'un véhicule (JPQL @Modifying)",
            description = "Met à jour le statut d'un véhicule directement via une requête JPQL UPDATE"
    )
    public Vehicule updateStatut(
            @PathVariable Long idVehicule,
            @PathVariable StatutVehicule statut) {
        return vehiculeService.updateStatutVehicule(idVehicule, statut);
    }
}
