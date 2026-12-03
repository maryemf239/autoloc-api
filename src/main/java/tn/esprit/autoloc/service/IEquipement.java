package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Equipement;
import java.util.List;

public interface IEquipement {

    Equipement addEquipement(Equipement equipement);

    void deleteEquipement(long id);

    List<Equipement> retrieveEquipement();

    Equipement retrieveById(long id);

    Equipement updateEquipement(Equipement equipement);
}