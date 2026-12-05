package tn.esprit.marambouzadi4cce2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.marambouzadi4cce2.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation>findByClient_Email(String email);

    
    @Query("select res FROM Reservation res WHERE res.dateDebut < :d")


    List<Reservation> afficherReservationParDate(@Param("d") LocalDate date);
}
