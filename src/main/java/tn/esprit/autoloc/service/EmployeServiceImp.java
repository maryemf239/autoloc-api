
package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Repository.IEmployeRepository;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeServiceImp implements IEmploye {

    private final IEmployeRepository employeRepo;

    @Override
    public Employe addEmploye(Employe employe) {
        if (employe.getIdEmploye() != null) {
            throw new IllegalArgumentException(
                    "Un nouvel employé ne doit pas avoir d'identifiant"
            );
        }

        verifier(employe);

        return employeRepo.save(employe);
    }

    @Override
    public void deleteEmploye(long id) {
        if (!employeRepo.existsById(id)) {
            throw new ResourceNotFoundException("Employe", id);
        }

        employeRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employe> retrieveEmploye() {
        return employeRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Employe retrieveById(long id) {
        return employeRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employe", id)
                );
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        if (employe.getIdEmploye() == null) {
            throw new IllegalArgumentException(
                    "L'identifiant est obligatoire pour la mise à jour"
            );
        }

        Employe existant = retrieveById(employe.getIdEmploye());

        verifier(employe);

        existant.setNom(employe.getNom());
        existant.setPrenom(employe.getPrenom());
        existant.setRole(employe.getRole());
        existant.setAgence(employe.getAgence());

        return employeRepo.save(existant);
    }

    private void verifier(Employe employe) {
        if (employe.getNom() == null || employe.getNom().isBlank()) {
            throw new IllegalArgumentException(
                    "Le nom de l'employé est obligatoire"
            );
        }

        if (employe.getPrenom() == null || employe.getPrenom().isBlank()) {
            throw new IllegalArgumentException(
                    "Le prénom de l'employé est obligatoire"
            );
        }
    }
}
