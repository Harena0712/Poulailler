package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.Mortalite;

@Repository
public interface MortaliteRepository extends JpaRepository<Mortalite, Integer>{
    
}
