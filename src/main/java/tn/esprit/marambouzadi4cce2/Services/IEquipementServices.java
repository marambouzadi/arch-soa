package tn.esprit.marambouzadi4cce2.Services;
import tn.esprit.marambouzadi4cce2.Domain.Equipement;

import java.util.List;

public interface IEquipementServices {
    Equipement addEquipement(Equipement equipement);

    Equipement getEquipement(Long id);

    Equipement addEquipment(Equipement equipment);

    Equipement getEquipment(Long id);

    Equipement updateEquipement(Long id, Equipement equipment);

    void deleteEquipment(Long id);

    void deleteEquipement(Long id);

    List<Equipement> getAll();
}
