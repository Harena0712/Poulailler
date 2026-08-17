package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.CategorieNourriture;

@Repository
public interface CategorieNourritureRepository extends JpaRepository<CategorieNourriture, Integer>{
    
}