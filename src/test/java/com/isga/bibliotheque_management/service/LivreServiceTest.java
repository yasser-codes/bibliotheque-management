package com.isga.bibliotheque_management.service;

import com.isga.bibliotheque_management.entity.Livre;
import com.isga.bibliotheque_management.repository.EmpruntRepository;
import com.isga.bibliotheque_management.repository.LivreRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LivreServiceTest {

    @Autowired
    private LivreService livreService;

    @Autowired
    private LivreRepository livreRepository;

    @Autowired
    private EmpruntRepository empruntRepository;

    @BeforeEach
    void nettoyerBase() {
        empruntRepository.deleteAll();
        livreRepository.deleteAll();
    }

    @Test
    void testSaveLivre() {
        Livre livre = new Livre("Java moderne", "Joshua Bloch");

        Livre resultat = livreService.saveLivre(livre);

        assertNotNull(resultat.getId());
        assertEquals("Java moderne", resultat.getTitre());
        assertEquals("Joshua Bloch", resultat.getAuteur());
        assertTrue(resultat.isDisponible());
    }

    @Test
    void testGetAllLivres() {
        livreService.saveLivre(new Livre("Spring Boot", "Craig Walls"));
        livreService.saveLivre(new Livre("Clean Code", "Robert C. Martin"));

        var livres = livreService.getAllLivres();

        assertEquals(2, livres.size());
    }

    @Test
    void testGetLivreById() {
        Livre livreSauvegarde =
                livreService.saveLivre(new Livre("JUnit", "Kent Beck"));

        Livre resultat =
                livreService.getLivreById(livreSauvegarde.getId());

        assertNotNull(resultat);
        assertEquals("JUnit", resultat.getTitre());
    }

    @Test
    void testDeleteLivre() {
        Livre livreSauvegarde =
                livreService.saveLivre(new Livre("Hibernate", "Gavin King"));

        livreService.deleteLivre(livreSauvegarde.getId());

        Livre resultat =
                livreService.getLivreById(livreSauvegarde.getId());

        assertNull(resultat);
    }
}