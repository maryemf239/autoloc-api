package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Paiement;
import java.util.List;

public interface IPaiement {

    Paiement addPaiement(Paiement paiement);

    void deletePaiement(long id);

    List<Paiement> retrievePaiement();

    Paiement retrieveById(long id);

    Paiement updatePaiement(Paiement paiement);
}