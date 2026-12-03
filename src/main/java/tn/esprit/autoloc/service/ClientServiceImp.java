package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.ClientDto;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.Repository.IClientRepository;
import tn.esprit.autoloc.mapper.IClientMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImp implements IClient {

    private final IClientRepository clientRepo;
    private final IClientMapper clientMapper;

    @Override
    public Client addClient(Client client) {
        if (client.getIdClient() != null) {
            throw new IllegalArgumentException("Un nouveau client ne doit pas avoir d'identifiant");
        }

        if (client.getNom() == null || client.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du client est obligatoire");
        }

        if (client.getEmail() == null || client.getEmail().isBlank()) {
            throw new IllegalArgumentException("L'email du client est obligatoire");
        }

        return clientRepo.save(client);
    }

    @Override
    public Client retrieveById(long id) {
        return clientRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    @Override
    public List<Client> retrieveClient() {
        return clientRepo.findAll();
    }

    @Override
    public Client updateClient(Client client) {
        if (client.getIdClient() == null) {
            throw new IllegalArgumentException("L'identifiant du client est obligatoire");
        }

        Client existant = retrieveById(client.getIdClient());

        if (client.getNom() == null || client.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du client est obligatoire");
        }

        if (client.getEmail() == null || client.getEmail().isBlank()) {
            throw new IllegalArgumentException("L'email du client est obligatoire");
        }

        existant.setNom(client.getNom());
        existant.setPrenom(client.getPrenom());
        existant.setEmail(client.getEmail());
        existant.setTelephone(client.getTelephone());
        existant.setNumPermis(client.getNumPermis());
        existant.setDateInscription(client.getDateInscription());

        return clientRepo.save(existant);
    }

    @Override
    public void deleteClient(long id) {
        if (!clientRepo.existsById(id)) {
            throw new ResourceNotFoundException("Client", id);
        }

        clientRepo.deleteById(id);
    }

    @Override
    public ClientDto recuperClientDto(Long id) {
        Client client = clientRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));

        return clientMapper.convertToDto(client);
    }

    @Override
    public ClientDto ajouterClientDto(ClientDto clientDto) {

        Client client = clientMapper.convertToEntity(clientDto);

        Client savedClient = clientRepo.save(client);

        return clientMapper.convertToDto(savedClient);
    }
}