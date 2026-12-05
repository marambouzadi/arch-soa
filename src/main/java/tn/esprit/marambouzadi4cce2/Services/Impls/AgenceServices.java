package tn.esprit.marambouzadi4cce2.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.marambouzadi4cce2.Domain.Agence;
import tn.esprit.marambouzadi4cce2.Repository.IAgenceRepository;

import tn.esprit.marambouzadi4cce2.Services.IAgenceServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServices implements IAgenceServices {

    private final IAgenceRepository iAgenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        return iAgenceRepository.save(agence);
    }

    @Override
    public Agence getAgence(Long id) {
        return iAgenceRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("agence not found"));
    }

    @Override
    public Agence updateAgence(Long id, Agence agence) {
        agence.setIdAgence(id);
        return iAgenceRepository.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        iAgenceRepository.deleteById(id);
    }

    @Override
    public List<Agence> getAll() {
        return iAgenceRepository.findAll();
    }
}