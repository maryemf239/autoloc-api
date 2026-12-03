package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;
import java.util.List;

public interface IContrat {

    Contrat addContrat(Contrat contrat);

    void deleteContrat(long id);

    List<Contrat> retrieveContrat();

    Contrat retrieveById(long id);

    Contrat updateContrat(Contrat contrat);
}