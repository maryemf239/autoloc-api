
package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Repository.IEquipementRepository;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipementServiceImp implements IEquipement {

    private final IEquipementRepository equipementRepo;

    @Override
    public Equipement addEquipement(Equipement equipement) {
        if (equipement.getIdEquipement() != null) {
            throw new IllegalArgumentException(
                    "Un nouvel équipement ne doit pas avoir d'identifiant"
            );
        }

        verifier(equipement);

        return equipementRepo.save(equipement);
    }

    @Override
    public void deleteEquipement(long id) {
        if (!equipementRepo.existsById(id)) {
            throw new ResourceNotFoundException("Equipement", id);
        }

        equipementRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipement> retrieveEquipement() {
        return equipementRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Equipement retrieveById(long id) {
        return equipementRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Equipement", id)
                );
    }

    @Override
    public Equipement updateEquipement(Equipement equipement) {
        if (equipement.getIdEquipement() == null) {
            throw new IllegalArgumentException(
                    "L'identifiant est obligatoire pour la mise à jour"
            );
        }

        Equipement existant = retrieveById(equipement.getIdEquipement());

        verifier(equipement);

        existant.setLibelle(equipement.getLibelle());

        return equipementRepo.save(existant);
    }

    private void verifier(Equipement equipement) {
        if (equipement.getLibelle() == null
                || equipement.getLibelle().isBlank()) {
            throw new IllegalArgumentException(
                    "Le libellé de l'équipement est obligatoire"
            );
        }
    }
}
