package com.famille.poussin.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.StatutLot;

@Repository
public interface StatutLotRepository extends JpaRepository<StatutLot, Integer> {

    Optional<StatutLot> findByLibelle(String libelle);
}
