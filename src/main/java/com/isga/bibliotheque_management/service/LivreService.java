package com.isga.bibliotheque_management.service;

import com.isga.bibliotheque_management.entity.Livre;
import com.isga.bibliotheque_management.repository.LivreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivreService {

    private final LivreRepository livreRepository;

    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    public List<Livre> getAllLivres() {
        return livreRepository.findAll();
    }

    public Livre saveLivre(Livre livre) {
        return livreRepository.save(livre);
    }

    public void deleteLivre(Long id) {
        livreRepository.deleteById(id);
    }

    public Livre getLivreById(Long id) {
        return livreRepository.findById(id).orElse(null);
    }
}