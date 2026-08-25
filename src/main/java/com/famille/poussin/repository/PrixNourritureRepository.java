package com.famille.poussin.repository;

import java.util.Optional;
import java.util.List;
import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.PrixNourriture;
import com.famille.poussin.model.TypeNourriture;

@Repository
public interface PrixNourritureRepository extends JpaRepository<PrixNourriture, Integer> {

    Optional<PrixNourriture> findTopByTypeNourritureAndDateEffetLessThanEqualOrderByDateEffetDescIdDesc(
            TypeNourriture typeNourriture, LocalDateTime date);

    List<PrixNourriture> findAllByOrderByDateEffetAscIdAsc();
}
