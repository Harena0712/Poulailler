package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.Unite;

@Repository
public interface UniteRepository extends JpaRepository<Unite, Integer>{
    
}