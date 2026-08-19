package com.famille.poussin.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.Lot;

@Repository
public interface LotRepository extends JpaRepository<Lot, Integer>{
    Optional<Lot> findByNom(String nom);
}