package tn.esprit.marambouzadi4cce2.Services;

import tn.esprit.marambouzadi4cce2.Domain.CategorieVehicule;
import tn.esprit.marambouzadi4cce2.Domain.StatutVehicule;
import tn.esprit.marambouzadi4cce2.Domain.Vehicule;
import tn.esprit.marambouzadi4cce2.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeRequestDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeResponseDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeServices {
    Vehicule addVehicule(Vehicule vehicule);

    Vehicule getVehicule(Long id);

    Vehicule updateVehicule(Long id, Vehicule vehicule);

    void deleteVehicule(Long id);

    List<Vehicule> getAll();

    Vehicule assignToAgence(long idVehicule, long idAgence);

   // VehiculeDTO getVehiculeDTO(long idVehicule);

    Vehicule assignToEquipments(long idVehicule, long idEquipement);

    Vehicule unassignToEquipments(long idVehicule, long idEquipement);
    Vehicule unassignToAgence(long idVehicule, long idAgence);
    Vehicule addVehiculeandAssigneToAgence(Vehicule vehicule, Long idAgence);
   //signature
    //VehiculeDTO toDto(Vehicule vehicule);
    VehiculeDTO getVehiculeDTO(Long id);
    List<Vehicule> affricherVehiculeByCategorie(CategorieVehicule categorie);
    List<Vehicule> afficherCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min , BigDecimal max );
    List<Vehicule> afficherlisteVehiculesReservation(String email);
    void alert ();

    // Atelier DTO, Keywords & Jointures
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    // K1 - K10
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3MoinsChers();
    List<VehiculeResumeDTO> findByAgenceId(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // J1 - J8
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    VehiculeResponseDTO findByIdAvecEquipements(Long id);
    List<NbVehiculesAgenceDTO> compterParAgence();
}
