package tn.esprit.marambouzadi4cce2.Repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import tn.esprit.marambouzadi4cce2.Domain.CategorieVehicule;
import tn.esprit.marambouzadi4cce2.Domain.StatutVehicule;
import tn.esprit.marambouzadi4cce2.Domain.Vehicule;
import tn.esprit.marambouzadi4cce2.web.dto.NbVehiculesAgenceDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule,Long> {
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min , BigDecimal max );


    @Query("SELECT v FROM Vehicule v join v.reservations res join res.client c where c.email= :email  ")
    List<Vehicule> listeVehiculesReservation(String email);

    //atelier
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule c, StatutVehicule s);
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();
    List<Vehicule> findByAgenceIdAgence(Long agenceId);
    List<Vehicule> findByAgenceIsNull();
    //join
    // J1
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);

    // J2
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);

    // J3
    @Query("""
    SELECT v FROM Vehicule v JOIN v.equipements e
    GROUP BY v
    HAVING COUNT(e) >= :n
    """)
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);

    // J4
    @Query("""
    SELECT DISTINCT v FROM Vehicule v
    JOIN v.reservations r JOIN r.client c
    WHERE c.idClient = :clientId
    """)
    List<Vehicule> findReservesParClient(@Param("clientId") Long clientId);

    // J5
    @Query("SELECT v FROM Vehicule v LEFT JOIN v.reservations r WHERE r IS NULL")
    List<Vehicule> findJamaisReserves();

    // J6 (adapter dateDebut / dateFin ; si dateFin peut être nulle : OR m.dateFin IS NULL)
    @Query("""
    SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m
    WHERE :date >= m.dateDebut AND (m.dateFin IS NULL OR :date <= m.dateFin)
    """)
    List<Vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);

    // J7
    @Query("""
    SELECT v FROM Vehicule v
    LEFT JOIN FETCH v.agence
    LEFT JOIN FETCH v.equipements
    WHERE v.idVehicule = :id
    """)
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);

    // J8
    @Query("""
    SELECT new tn.esprit.marambouzadi4cce2.web.dto.NbVehiculesAgenceDTO(a.nom, COUNT(v))
    FROM Agence a LEFT JOIN a.vehicules v
    GROUP BY a.idAgence, a.nom
    """)
    List<NbVehiculesAgenceDTO> compterParAgence();
}
