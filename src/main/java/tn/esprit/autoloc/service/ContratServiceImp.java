
package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Repository.IContratRepository;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImp implements IContrat {

    private final IContratRepository contratRepo;

    @Override
    public Contrat addContrat(Contrat contrat) {
        if (contrat.getIdContrat() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau contrat ne doit pas avoir d'identifiant"
            );
        }

        verifierMontant(contrat.getMontantTotal());

        return contratRepo.save(contrat);
    }

    @Override
    public void deleteContrat(long id) {
        if (!contratRepo.existsById(id)) {
            throw new ResourceNotFoundException("Contrat", id);
        }

        contratRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> retrieveContrat() {
        return contratRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Contrat retrieveById(long id) {
        return contratRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contrat", id)
                );
    }

    @Override
    public Contrat updateContrat(Contrat contrat) {
        if (contrat.getIdContrat() == null) {
            throw new IllegalArgumentException(
                    "L'identifiant est obligatoire pour la mise à jour"
            );
        }

        Contrat contratExistant = retrieveById(contrat.getIdContrat());

        verifierMontant(contrat.getMontantTotal());

        contratExistant.setDateSignature(contrat.getDateSignature());
        contratExistant.setMontantTotal(contrat.getMontantTotal());
        contratExistant.setValide(contrat.getValide());

        return contratRepo.save(contratExistant);
    }

    private void verifierMontant(BigDecimal montant) {
        if (montant == null || montant.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Le montant total ne peut pas être négatif ou nul."
            );
        }
    }
}

