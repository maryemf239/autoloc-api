package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;
import java.util.List;

public interface IEmploye {

    Employe addEmploye(Employe employe);

    void deleteEmploye(long id);

    List<Employe> retrieveEmploye();

    Employe retrieveById(long id);

    Employe updateEmploye(Employe employe);
}