package tn.esprit.marambouzadi4cce2.web.controller;


import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.marambouzadi4cce2.Domain.Equipement;
import tn.esprit.marambouzadi4cce2.Services.IEquipementServices;

@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementServices equipementServices;

    @GetMapping
    public List<Equipement> getAll() {
        return equipementServices.getAll();
    }

    @GetMapping("/{id}")
    public Equipement getEquipement(@PathVariable Long id) {
        return equipementServices.getEquipement(id);
    }

    @PostMapping
    public Equipement add(@RequestBody Equipement equipement) {
        return equipementServices.addEquipement(equipement);
    }

    @PutMapping("/{id}")
    public Equipement update(@PathVariable Long id, @RequestBody Equipement equipement) {
        return equipementServices.updateEquipement(id, equipement);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        equipementServices.deleteEquipement(id);
    }
}