
package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Repository.IPaiementRepository;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaiementServiceImp implements IPaiement {

    private final IPaiementRepository paiementRepo;

    @Override
    public Paiement addPaiement(Paiement paiement) {
        if (paiement.getIdPaiement() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau paiement ne doit pas avoir d'identifiant"
            );
        }

        return paiementRepo.save(paiement);
    }

    @Override
    public void deletePaiement(long id) {
        if (!paiementRepo.existsById(id)) {
            throw new ResourceNotFoundException("Paiement", id);
        }

        paiementRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Paiement> retrievePaiement() {
        return paiementRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Paiement retrieveById(long id) {
        return paiementRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Paiement", id)
                );
    }

    @Override
    public Paiement updatePaiement(Paiement paiement) {
        if (paiement.getIdPaiement() == null) {
            throw new IllegalArgumentException(
                    "L'identifiant est obligatoire pour la mise à jour"
            );
        }

        Paiement existant = retrieveById(paiement.getIdPaiement());

        existant.setMontant(paiement.getMontant());
        existant.setDatePaiement(paiement.getDatePaiement());
        existant.setModePaiement(paiement.getModePaiement());
        existant.setContrat(paiement.getContrat());

        return paiementRepo.save(existant);
    }
}
