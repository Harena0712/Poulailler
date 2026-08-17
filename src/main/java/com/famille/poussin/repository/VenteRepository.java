package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.Vente;

@Repository
public interface VenteRepository extends JpaRepository<Vente, Integer>{
    
}
