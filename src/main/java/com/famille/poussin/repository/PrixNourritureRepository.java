package com.famille.poussin.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.PrixNourriture;
import com.famille.poussin.model.TypeNourriture;

@Repository
public interface PrixNourritureRepository extends JpaRepository<PrixNourriture, Integer> {

    Optional<PrixNourriture> findTopByTypeNourritureOrderByDateEffetDesc(TypeNourriture typeNourriture);

    @Query("""
        SELECT p FROM PrixNourriture p
        WHERE p.dateEffet = (
            SELECT MAX(p2.dateEffet)
            FROM PrixNourriture p2
            WHERE p2.typeNourriture = p.typeNourriture
        )
        """)
    List<PrixNourriture> findPrixActuelsTousTypes();
}