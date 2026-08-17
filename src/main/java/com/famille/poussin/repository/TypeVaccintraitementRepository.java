package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.TypeVaccintraitement;

@Repository
public interface TypeVaccintraitementRepository extends JpaRepository<TypeVaccintraitement, Integer>{
    
}
