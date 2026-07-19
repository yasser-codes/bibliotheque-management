package com.isga.bibliotheque_management.service;

import com.isga.bibliotheque_management.entity.Membre;
import com.isga.bibliotheque_management.repository.MembreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembreService {

    private final MembreRepository membreRepository;

    public MembreService(MembreRepository membreRepository) {
        this.membreRepository = membreRepository;
    }

    public List<Membre> getAllMembres() {
        return membreRepository.findAll();
    }

    public Membre saveMembre(Membre membre) {
        return membreRepository.save(membre);
    }

    public void deleteMembre(Long id) {
        membreRepository.deleteById(id);
    }

    public Membre getMembreById(Long id) {
        return membreRepository.findById(id).orElse(null);
    }
}