
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgence;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
@Tag(name = "Agence", description = "Gestion des agences AutoLoc")
public class AgenceController {

    private final IAgence agenceService;

    @PostMapping
    @Operation(summary = "Ajouter une agence")
    public ResponseEntity<Agence> addAgence(@RequestBody Agence agence) {
        Agence nouvelleAgence = agenceService.addAgence(agence);
        return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleAgence);
    }

    @GetMapping
    @Operation(summary = "Afficher toutes les agences")
    public ResponseEntity<List<Agence>> getAllAgences() {
        return ResponseEntity.ok(agenceService.retrieveAgence());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Rechercher une agence par son identifiant")
    public ResponseEntity<Agence> getAgenceById(@PathVariable long id) {
        return ResponseEntity.ok(agenceService.retrieveById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une agence")
    public ResponseEntity<Agence> updateAgence(
            @PathVariable long id,
            @RequestBody Agence agence) {

        agence.setIdAgence(id);
        return ResponseEntity.ok(agenceService.updateAgence(agence));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une agence")
    public ResponseEntity<Void> deleteAgence(@PathVariable long id) {
        agenceService.deleteAgence(id);
        return ResponseEntity.noContent().build();
    }
}

