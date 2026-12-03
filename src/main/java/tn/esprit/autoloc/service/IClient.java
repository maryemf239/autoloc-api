package tn.esprit.autoloc.service;

import tn.esprit.autoloc.DTO.ClientDto;
import tn.esprit.autoloc.domain.Client;

import java.util.List;

public interface IClient {

    Client addClient(Client client);

    Client retrieveById(long id);

    List<Client> retrieveClient();

    Client updateClient(Client client);

    void deleteClient(long id);

    ClientDto recuperClientDto(Long id);

    ClientDto ajouterClientDto(ClientDto clientDto);
}