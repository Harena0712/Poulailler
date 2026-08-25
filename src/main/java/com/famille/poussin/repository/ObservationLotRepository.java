package com.famille.poussin.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.*;

@Repository
public interface ObservationLotRepository extends JpaRepository<ObservationLot, Integer>{
    Optional<List<ObservationLot>> findAllByLot(Lot lot);
    List<ObservationLot> findAllByLotOrderByDateDesc(Lot lot);
}
