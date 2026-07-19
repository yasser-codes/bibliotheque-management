package com.isga.bibliotheque_management.repository;

import com.isga.bibliotheque_management.entity.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {

}