package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.TypeMouvementStock;

@Repository
public interface TypeMouvementStockRepository extends JpaRepository<TypeMouvementStock, Integer>{
    
}