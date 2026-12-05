package tn.esprit.marambouzadi4cce2.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.marambouzadi4cce2.Domain.Equipement;
import tn.esprit.marambouzadi4cce2.Repository.IEquipementRepository;
import tn.esprit.marambouzadi4cce2.Services.IEquipementServices;

import java.util.List;

    @Service
    @RequiredArgsConstructor
    public class EquipementServices implements IEquipementServices {

        private final IEquipementRepository iEquipementRepository;

        @Override
        public Equipement addEquipement(Equipement equipement) {
            return iEquipementRepository.save(equipement);
        }

        @Override
        public Equipement getEquipement(Long id) {
            return iEquipementRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("equipement not found"));
        }

        @Override
        public Equipement addEquipment(Equipement equipment) {
            return null;
        }

        @Override
        public Equipement getEquipment(Long id) {
            return null;
        }

        @Override
        public Equipement updateEquipement(Long id, Equipement equipement) {
            equipement.setIdEquipement(id);
            return iEquipementRepository.save(equipement);
        }

        @Override
        public void deleteEquipment(Long id) {

        }

        @Override
        public void deleteEquipement(Long id) {
            iEquipementRepository.deleteById(id);
        }

        @Override
        public List<Equipement> getAll() {
            return iEquipementRepository.findAll();
        }

}
