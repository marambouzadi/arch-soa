package tn.esprit.marambouzadi4cce2.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.marambouzadi4cce2.Domain.CategorieVehicule;
import tn.esprit.marambouzadi4cce2.Domain.StatutVehicule;
import tn.esprit.marambouzadi4cce2.Domain.Vehicule;
import tn.esprit.marambouzadi4cce2.Services.IVehiculeServices;
import tn.esprit.marambouzadi4cce2.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeRequestDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeResponseDTO;
import tn.esprit.marambouzadi4cce2.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Tag(name =  "VehiculeMaram", description="Gestion : vehicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("vehicules")
public class VehiculeController {
    private final IVehiculeServices iVehiculeServices;
    @Operation(summary = "Liste : Vehicule")
    @PostMapping("add")
    Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return iVehiculeServices.addVehicule(vehicule);
    }

    @PutMapping("{id}")
    Vehicule modifierVehiculr(@PathVariable long id, @RequestBody Vehicule vehicule) {
        return iVehiculeServices.updateVehicule(id, vehicule);
    }

    @DeleteMapping("{id}")
    void supprimerVehicule(@PathVariable long id) {
        iVehiculeServices.deleteVehicule(id);
    }

    @PutMapping("assignToAgence/{idVehicule}/{idAgence}")
    Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return iVehiculeServices.assignToAgence(idVehicule,idAgence);
    }
    @PutMapping("unassignToAgence/{idVehicule}/{idAgence}")
    Vehicule unassignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return iVehiculeServices.unassignToAgence(idVehicule,idAgence);
    }

    @PutMapping("assignToEquipments/{idVehicule}/{idEquipement}")
            Vehicule assignToEquipments(@PathVariable long idVehicule, @PathVariable long idEquipement)
    {

        return iVehiculeServices.assignToEquipments(idVehicule, idEquipement);
    }
    @PutMapping("unassignToEquipments/{idVehicule}/{idEquipement}")
    Vehicule unassignToEquipments(@PathVariable long idVehicule, @PathVariable long idEquipement)
    {

        return iVehiculeServices.unassignToEquipments(idVehicule, idEquipement);
    }
@PostMapping("/addVehiculeandAssigneToAgence/{idAgence}")
Vehicule addVehiculeandAssigneToAgence(@RequestBody Vehicule vehicule , @PathVariable Long idAgence)
{
    return iVehiculeServices.addVehiculeandAssigneToAgence(vehicule,idAgence);
}

@GetMapping("/getDto/{idVhicule}")
    VehiculeDTO getVehiculeDTO(@PathVariable Long idVhicule)
{
    return iVehiculeServices.getVehiculeDTO(idVhicule);
}
@GetMapping("/listervehiculesCategorie/{categorie}")
    List<Vehicule>listervehicule(@PathVariable CategorieVehicule categorie){
         return iVehiculeServices.affricherVehiculeByCategorie(categorie);
    }
    @GetMapping("/listervehiculesCategorieandtarif/{categorie}/{min}/{max}")
    List<Vehicule>listervehicule(@PathVariable CategorieVehicule categorie, @PathVariable BigDecimal min, @PathVariable BigDecimal max){
        return iVehiculeServices.afficherCategorieAndTarifJournalierBetween(categorie, min ,max);
    }

    @GetMapping("/vehicule/tarif/{email}")
    List<Vehicule> VehiculesReservationemail(@PathVariable String email) {
        return  iVehiculeServices.afficherlisteVehiculesReservation(email);
    }
    //atelier
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return iVehiculeServices.findAll();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return iVehiculeServices.findById(id);
    }

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehiculeServices.create(dto));
    }

    // K1 - K10
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return iVehiculeServices.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie-statut/{categorie}/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {
        return iVehiculeServices.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return iVehiculeServices.findByTarifBetween(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return iVehiculeServices.findByModeleContaining(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return iVehiculeServices.findByCategories(categories);
    }

    @GetMapping("/existe/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return iVehiculeServices.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/count/statut/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return iVehiculeServices.countByStatut(statut);
    }

    @GetMapping("/top3-moins-chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return iVehiculeServices.findTop3MoinsChers();
    }

    @GetMapping("/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgenceId(@PathVariable Long agenceId) {
        return iVehiculeServices.findByAgenceId(agenceId);
    }

    @GetMapping("/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return iVehiculeServices.findSansAgence();
    }

    // J1 - J8
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return iVehiculeServices.findByVilleAgence(ville);
    }

    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return iVehiculeServices.findByEquipement(libelle);
    }

    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return iVehiculeServices.findAvecAuMoinsNEquipements(n);
    }

    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return iVehiculeServices.findReservesParClient(clientId);
    }

    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return iVehiculeServices.findJamaisReserves();
    }

    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return iVehiculeServices.findEnMaintenanceLe(date);
    }

    @GetMapping("/{id}/equipements")
    public VehiculeResponseDTO findByIdAvecEquipements(@PathVariable Long id) {
        return iVehiculeServices.findByIdAvecEquipements(id);
    }

    @GetMapping("/stats/par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return iVehiculeServices.compterParAgence();
    }
}
