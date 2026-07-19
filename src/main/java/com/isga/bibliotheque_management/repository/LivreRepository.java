package com.isga.bibliotheque_management.repository;

import com.isga.bibliotheque_management.entity.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepository extends JpaRepository<Livre, Long> {

}