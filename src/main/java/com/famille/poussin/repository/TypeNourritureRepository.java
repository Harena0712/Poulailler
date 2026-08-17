package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.TypeNourriture;

@Repository
public interface TypeNourritureRepository extends JpaRepository<TypeNourriture, Integer>{
    
}