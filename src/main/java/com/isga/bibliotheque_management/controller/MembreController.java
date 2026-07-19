package com.isga.bibliotheque_management.controller;

import com.isga.bibliotheque_management.entity.Membre;
import com.isga.bibliotheque_management.service.MembreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membres")
public class MembreController {

    private final MembreService membreService;

    public MembreController(MembreService membreService) {
        this.membreService = membreService;
    }

    @GetMapping
    public List<Membre> getAllMembres() {
        return membreService.getAllMembres();
    }

    @GetMapping("/{id}")
    public Membre getMembreById(@PathVariable Long id) {
        return membreService.getMembreById(id);
    }

    @PostMapping
    public Membre createMembre(@RequestBody Membre membre) {
        return membreService.saveMembre(membre);
    }

    @DeleteMapping("/{id}")
    public void deleteMembre(@PathVariable Long id) {
        membreService.deleteMembre(id);
    }
}