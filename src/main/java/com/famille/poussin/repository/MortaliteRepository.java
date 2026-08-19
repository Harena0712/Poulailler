package com.famille.poussin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.*;

@Repository
public interface MortaliteRepository extends JpaRepository<Mortalite, Integer>{
    List<Mortalite> findByLot(Lot lot);
}
