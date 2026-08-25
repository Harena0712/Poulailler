package com.famille.poussin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import com.famille.poussin.model.Lot;

import com.famille.poussin.model.VaccinTraitement;

@Repository
public interface VaccinTraitementRepository extends JpaRepository<VaccinTraitement, Integer>{
    List<VaccinTraitement> findByLotOrderByDateDesc(Lot lot);
}
