package tn.esprit.marambouzadi4cce2.Services;

import org.springframework.data.repository.query.Param;
import tn.esprit.marambouzadi4cce2.Domain.Equipement;
import tn.esprit.marambouzadi4cce2.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationServices {
    Reservation addReservation(Reservation reservation);

    Reservation getReservation(Long id);

    Reservation updateReservation(Long id, Reservation reservation);

    void deleteReservation(Long id);
    List<Reservation> listReservationParDate(LocalDate date);
    List<Reservation> getAll();



}
