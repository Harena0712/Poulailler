package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.StatutVaccinTraitement;

@Repository
public interface StatutVaccinTraitementRepository extends JpaRepository<StatutVaccinTraitement, Integer>{
    
}
