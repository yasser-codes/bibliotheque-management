package com.isga.bibliotheque_management.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LivreTest {

    @Test
    void testCreationLivre() {

        Livre livre = new Livre("Spring Boot", "Craig Walls");

        assertEquals("Spring Boot", livre.getTitre());
        assertEquals("Craig Walls", livre.getAuteur());
        assertTrue(livre.isDisponible());

    }
}