package tn.esprit.marambouzadi4cce2.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDTO {

    @NotNull(message = "le champs immatriculation est obligatoir")
    // les champs may9al9ouch aadi nahjem na9es w nzid
    private String immatriculation;
     @NotBlank (message = "la marque ne doit pas etre vide")
    private String marque;

    private String modele;
    @NotNull( message = "tarif obligatoir ")
    @Positive(message = "le tarif +")
    private BigDecimal tarifJournalier;
    private  String nomAgence;

}
