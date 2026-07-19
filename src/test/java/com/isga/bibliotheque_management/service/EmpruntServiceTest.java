package com.isga.bibliotheque_management.service;

import com.isga.bibliotheque_management.entity.Emprunt;
import com.isga.bibliotheque_management.entity.Livre;
import com.isga.bibliotheque_management.entity.Membre;
import com.isga.bibliotheque_management.repository.EmpruntRepository;
import com.isga.bibliotheque_management.repository.LivreRepository;
import com.isga.bibliotheque_management.repository.MembreRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EmpruntServiceTest {

    @Autowired
    private EmpruntService empruntService;

    @Autowired
    private EmpruntRepository empruntRepository;

    @Autowired
    private LivreRepository livreRepository;

    @Autowired
    private MembreRepository membreRepository;

    @BeforeEach
    void nettoyerBase() {
        empruntRepository.deleteAll();
        livreRepository.deleteAll();
        membreRepository.deleteAll();
    }

    @Test
    void testSaveEmprunt() {

        Livre livre = livreRepository.save(
                new Livre("Spring Boot", "Craig Walls"));

        Membre membre = membreRepository.save(
                new Membre("Ahmed", "ahmed@gmail.com"));

        Emprunt emprunt = new Emprunt();

        emprunt.setDateEmprunt(LocalDate.now());
        emprunt.setDateRetour(LocalDate.now().plusDays(7));
        emprunt.setLivre(livre);
        emprunt.setMembre(membre);

        Emprunt resultat = empruntService.saveEmprunt(emprunt);

        assertNotNull(resultat.getId());
        assertEquals(livre.getId(), resultat.getLivre().getId());
        assertEquals(membre.getId(), resultat.getMembre().getId());
    }

    @Test
    void testGetAllEmprunts() {

        Livre livre = livreRepository.save(
                new Livre("Java", "James"));

        Membre membre = membreRepository.save(
                new Membre("Sara", "sara@gmail.com"));

        Emprunt emprunt = new Emprunt();
        emprunt.setDateEmprunt(LocalDate.now());
        emprunt.setDateRetour(LocalDate.now().plusDays(5));
        emprunt.setLivre(livre);
        emprunt.setMembre(membre);

        empruntService.saveEmprunt(emprunt);

        List<Emprunt> liste = empruntService.getAllEmprunts();

        assertEquals(1, liste.size());
    }

    @Test
    void testDeleteEmprunt() {

        Livre livre = livreRepository.save(
                new Livre("Docker", "Nigel"));

        Membre membre = membreRepository.save(
                new Membre("Ali", "ali@gmail.com"));

        Emprunt emprunt = new Emprunt();

        emprunt.setDateEmprunt(LocalDate.now());
        emprunt.setDateRetour(LocalDate.now().plusDays(3));
        emprunt.setLivre(livre);
        emprunt.setMembre(membre);

        Emprunt resultat = empruntService.saveEmprunt(emprunt);

        Long id = resultat.getId();

        empruntService.deleteEmprunt(id);

        assertFalse(empruntRepository.existsById(id));
    }

    @Test
    void testGetEmpruntById() {

        Livre livre = livreRepository.save(
                new Livre("Hibernate", "Gavin"));

        Membre membre = membreRepository.save(
                new Membre("Nadia", "nadia@gmail.com"));

        Emprunt emprunt = new Emprunt();

        emprunt.setDateEmprunt(LocalDate.now());
        emprunt.setDateRetour(LocalDate.now().plusDays(2));
        emprunt.setLivre(livre);
        emprunt.setMembre(membre);

        Emprunt sauvegarde = empruntService.saveEmprunt(emprunt);

        Emprunt resultat =
                empruntService.getEmpruntById(sauvegarde.getId());

        assertNotNull(resultat);
        assertEquals(sauvegarde.getId(), resultat.getId());
    }
}