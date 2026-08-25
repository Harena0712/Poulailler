package com.famille.poussin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.*;

@Repository
public interface VenteRepository extends JpaRepository<Vente, Integer>{
    List<Vente> findByLot(Lot lot);
    List<Vente> findByLotOrderByDateDesc(Lot lot);
}
