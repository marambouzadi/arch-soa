package tn.esprit.marambouzadi4cce2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.marambouzadi4cce2.Domain.Equipement;

public interface IEquipementRepository extends JpaRepository<Equipement, Long> {
}
