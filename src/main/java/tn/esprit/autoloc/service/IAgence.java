package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgence {

    Agence addAgence(Agence agence);

    void deleteAgence(long id);

    List<Agence> retrieveAgence();

    Agence retrieveById(long id);

    Agence updateAgence(Agence agence);
}