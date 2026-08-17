package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.StockNourriture;

@Repository
public interface StockNourritureRepository extends JpaRepository<StockNourriture, Integer>{
    
}