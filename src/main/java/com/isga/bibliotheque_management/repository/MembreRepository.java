package com.isga.bibliotheque_management.repository;

import com.isga.bibliotheque_management.entity.Membre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembreRepository extends JpaRepository<Membre, Long> {

}