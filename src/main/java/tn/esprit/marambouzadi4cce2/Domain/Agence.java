package tn.esprit.marambouzadi4cce2.Domain;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idAgence;
    String nom;
    String ville;
    String adresse;
    String telephone;
    @JsonManagedReference
    @ToString.Exclude
    @OneToMany(mappedBy = "agence")
    Set<Vehicule> vehicules;
    @ToString.Exclude
    @OneToMany(mappedBy = "agence")
    Set<Employe> employe;

    public void addVehicule(Vehicule vehicule) {
        if (this.vehicules == null) {
            this.vehicules = new java.util.HashSet<>();
        }
        this.vehicules.add(vehicule);
        vehicule.setAgence(this);
    }

}