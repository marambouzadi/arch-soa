package tn.esprit.marambouzadi4cce2.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.marambouzadi4cce2.Domain.Reservation;
import tn.esprit.marambouzadi4cce2.Services.IReservationServices;


import java.time.LocalDate;
import java.util.List;

@Tag(name = "ReservationMaram", description = "Gestion : reservation")
@RestController
@RequiredArgsConstructor
@RequestMapping("reservations")
public class ReservationController {

    private final IReservationServices iReservationServices;

    @Operation(summary = "Ajouter : Reservation")
    @PostMapping("add")
    Reservation createReservation(@RequestBody Reservation reservation) {
        return iReservationServices.addReservation(reservation);
    }

    @GetMapping("{id}")
    Reservation getReservation(@PathVariable Long id) {
        return iReservationServices.getReservation(id);
    }

    @PutMapping("{id}")
    Reservation modifierReservation(@PathVariable Long id, @RequestBody Reservation reservation) {
        return iReservationServices.updateReservation(id, reservation);
    }

    @DeleteMapping("{id}")
    void supprimerReservation(@PathVariable Long id) {
        iReservationServices.deleteReservation(id);
    }

    @GetMapping
    List<Reservation> getAllReservations() {
        return iReservationServices.getAll();
    }

    @GetMapping("byDate/{date}")
    List<Reservation> listerParDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return iReservationServices.listReservationParDate(date);
    }
}