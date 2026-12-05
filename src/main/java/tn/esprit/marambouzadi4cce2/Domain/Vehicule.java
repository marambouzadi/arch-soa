package tn.esprit.marambouzadi4cce2.Domain;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
     Long idVehicule;
     String immatriculation;
     String marque;
     String modele;
     @Enumerated(value = EnumType.STRING)
     CategorieVehicule categorie;
    @Enumerated(value = EnumType.STRING)
     StatutVehicule statut;
     BigDecimal tarifJournalier;
    @JsonBackReference
    @ToString.Exclude
    @ManyToOne
    Agence agence;
    @Builder.Default
    @ToString.Exclude
    @ManyToMany(cascade = CascadeType.PERSIST)
    Set<Equipement> equipements = new HashSet<>();

    @ToString.Exclude
    @OneToMany(mappedBy = "vehicule")
    Set<Reservation> reservations;

    @ToString.Exclude
    @OneToMany(mappedBy = "vehicule")
    Set<Maintenance> maintenances;


}
