package tn.esprit.marambouzadi4cce2.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.marambouzadi4cce2.Domain.Agence;
import tn.esprit.marambouzadi4cce2.Services.IAgenceServices;

import java.util.List;

@Tag(name = "AgenceMaram", description = "Gestion : agence")
@RestController
@RequiredArgsConstructor
@RequestMapping("agences")
public class AgenceController {

    private final IAgenceServices iAgenceServices;

    @Operation(summary = "Ajouter : Agence")
    @PostMapping("add")
    Agence createAgence(@RequestBody Agence agence) {
        return iAgenceServices.addAgence(agence);
    }

    @Operation(summary = "Détail : Agence")
    @GetMapping("{id}")
    Agence getAgence(@PathVariable Long id) {
        return iAgenceServices.getAgence(id);
    }

    @Operation(summary = "Modifier : Agence")
    @PutMapping("{id}")
    Agence modifierAgence(@PathVariable Long id, @RequestBody Agence agence) {
        return iAgenceServices.updateAgence(id, agence);
    }

    @Operation(summary = "Supprimer : Agence")
    @DeleteMapping("{id}")
    void supprimerAgence(@PathVariable Long id) {
        iAgenceServices.deleteAgence(id);
    }

    @Operation(summary = "Liste : Agence")
    @GetMapping
    List<Agence> getAllAgences() {
        return iAgenceServices.getAll();
    }
}