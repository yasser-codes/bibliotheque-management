package com.isga.bibliotheque_management.service;

import com.isga.bibliotheque_management.entity.Membre;
import com.isga.bibliotheque_management.repository.EmpruntRepository;
import com.isga.bibliotheque_management.repository.MembreRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MembreServiceTest {

    @Autowired
    private MembreService membreService;

    @Autowired
    private MembreRepository membreRepository;

    @Autowired
    private EmpruntRepository empruntRepository;

    @BeforeEach
    void nettoyerBase() {
        /*
         * Les emprunts doivent être supprimés avant les membres,
         * car la table EMPRUNTS possède une clé étrangère vers MEMBRES.
         */
        empruntRepository.deleteAll();
        membreRepository.deleteAll();
    }

    @Test
    void testSaveMembre() {
        Membre membre = new Membre(
                "Ahmed",
                "ahmed.test@gmail.com"
        );

        Membre resultat = membreService.saveMembre(membre);

        assertNotNull(resultat.getId());
        assertEquals("Ahmed", resultat.getNom());
        assertEquals("ahmed.test@gmail.com", resultat.getEmail());
        assertNotNull(resultat.getEmprunts());
        assertTrue(resultat.getEmprunts().isEmpty());
    }

    @Test
    void testGetAllMembres() {
        membreService.saveMembre(
                new Membre("Ahmed", "ahmed@gmail.com")
        );

        membreService.saveMembre(
                new Membre("Sara", "sara@gmail.com")
        );

        List<Membre> membres = membreService.getAllMembres();

        assertEquals(2, membres.size());
    }

    @Test
    void testGetMembreById() {
        Membre membreSauvegarde = membreService.saveMembre(
                new Membre("Yassine", "yassine@gmail.com")
        );

        Membre resultat =
                membreService.getMembreById(membreSauvegarde.getId());

        assertNotNull(resultat);
        assertEquals("Yassine", resultat.getNom());
        assertEquals("yassine@gmail.com", resultat.getEmail());
    }

    @Test
    void testGetMembreInexistant() {
        Membre resultat = membreService.getMembreById(9999L);

        assertNull(resultat);
    }

    @Test
    void testDeleteMembre() {
        Membre membreSauvegarde = membreService.saveMembre(
                new Membre("Nadia", "nadia@gmail.com")
        );

        Long id = membreSauvegarde.getId();

        membreService.deleteMembre(id);

        assertNull(membreService.getMembreById(id));
        assertFalse(membreRepository.existsById(id));
    }
}