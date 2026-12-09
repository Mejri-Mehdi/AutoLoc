package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrat Controller", description = "Gestion des contrats")
public class ContratController {

    private final IContratService contratService;

    @GetMapping
    public List<Contrat> findAll() {
        return contratService.findAll();
    }

    @GetMapping("/{id}")
    public Contrat findById(@PathVariable Long id) {
        return contratService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contrat create(@RequestBody Contrat contrat) {
        return contratService.create(contrat);
    }

    @PutMapping("/{id}")
    public Contrat update(@PathVariable Long id, @RequestBody Contrat contrat) {
        return contratService.update(id, contrat);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        contratService.deleteById(id);
    }

    @GetMapping("/chiffre-affaires")
    @Operation(
            summary = "Calculer le chiffre d'affaires total des contrats valides (JPQL SUM)",
            description = "Retourne la somme des montants totaux des contrats validés"
    )
    public BigDecimal getChiffreAffairesTotal() {
        return contratService.getChiffreAffairesTotal();
    }

    @GetMapping("/recherche")
    @Operation(
            summary = "Rechercher les contrats par validité et montant minimum (JPQL)",
            description = "Retourne les contrats filtrés par statut valide et montantTotal >= montantMin"
    )
    public List<Contrat> findByValideAndMontantMin(
            @RequestParam boolean valide,
            @RequestParam BigDecimal montantMin) {
        return contratService.findContratsByValideAndMontantMin(valide, montantMin);
    }
}
