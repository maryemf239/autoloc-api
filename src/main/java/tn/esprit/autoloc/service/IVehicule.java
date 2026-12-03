package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;
import java.util.List;

public interface IVehicule {

    Vehicule addVehicule(Vehicule vehicule);

    void deleteVehicule(long id);

    List<Vehicule> retrieveVehicule();

    Vehicule retrieveById(long id);

    Vehicule updateVehicule(Vehicule vehicule);
}