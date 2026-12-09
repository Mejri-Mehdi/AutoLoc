package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratService {
    Contrat create(Contrat contrat);
    Contrat findById(Long id);
    List<Contrat> findAll();
    Contrat update(Long id, Contrat contrat);
    void deleteById(Long id);

    BigDecimal getChiffreAffairesTotal();
    List<Contrat> findContratsByValideAndMontantMin(boolean valide, BigDecimal montantMin);
}
