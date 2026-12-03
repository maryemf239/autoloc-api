package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.DTO.ClientDto;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClient;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClient clientService;

    @GetMapping
    public List<Client> findAll() {
        return clientService.retrieveClient();
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
        return clientService.retrieveById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Client create(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @PutMapping
    public Client update(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        clientService.deleteClient(id);
    }

    @PostMapping("/addClDto")
    public ClientDto ajouterClientDto(@Valid @RequestBody ClientDto clientDto) {
        return clientService.ajouterClientDto(clientDto);
    }

    @GetMapping("/{id}/dto")
    public ClientDto recuperClientDto(@PathVariable Long id) {
        return clientService.recuperClientDto(id);
    }
}