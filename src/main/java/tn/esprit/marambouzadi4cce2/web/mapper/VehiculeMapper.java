package tn.esprit.marambouzadi4cce2.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.marambouzadi4cce2.Domain.Equipement;
import tn.esprit.marambouzadi4cce2.Domain.Vehicule;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeRequestDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeResponseDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
   @Mapping(source ="immatriculation",target ="immatriculation")
   @Mapping(source ="marque",target ="marque")
   @Mapping(source ="modele",target ="modele")
   @Mapping(source ="tarifJournalier",target ="tarifJournalier")
   @Mapping(source ="agence.nom",target ="nomAgence")
        VehiculeDTO toLegacyDto(Vehicule vehicule);

   @Mapping(target = "idVehicule", ignore = true)
   @Mapping(target = "immatriculation", ignore = true)
   @Mapping(target = "marque",ignore = true)
   @Mapping(target = "modele", ignore = true)
   @Mapping(target = "categorie", ignore = true)
   @Mapping(target = "statut", ignore = true)
   @Mapping(target = "tarifJournalier",source ="tarifJournalier")
   @Mapping(target = "agence", ignore = true)
   @Mapping(target = "equipements", ignore = true)
   @Mapping(target = "reservations", ignore = true)
   @Mapping(target = "maintenances", ignore = true)
   Vehicule toEntity(VehiculeDTO dto);



      @Mapping(target = "id", source = "idVehicule")
      @Mapping(target = "agenceNom", source = "agence.nom")
      @Mapping(target = "equipements", source = "equipements") // utilise toLibelle
      VehiculeResponseDTO toDto(Vehicule vehicule);

      @Mapping(target = "id", source = "idVehicule")
      VehiculeResumeDTO toResumeDto(Vehicule vehicule);
      List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

      @Mapping(target = "idVehicule", ignore = true)
      @Mapping(target = "statut", constant = "DISPONIBLE")
      @Mapping(target = "agence", ignore = true)
      @Mapping(target = "equipements", ignore = true)
      @Mapping(target = "reservations", ignore = true)
      @Mapping(target = "maintenances", ignore = true)
      Vehicule toEntity(VehiculeRequestDTO dto);

      default String toLibelle(Equipement equipement) {
         return equipement != null ? equipement.getLibelle() : null;
      }

}
