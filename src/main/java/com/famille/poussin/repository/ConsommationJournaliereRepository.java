package com.famille.poussin.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.famille.poussin.model.ConsommationJournaliere;

@Repository
public interface ConsommationJournaliereRepository extends JpaRepository<ConsommationJournaliere, Integer>{
    List<ConsommationJournaliere> findByDateBetween(LocalDateTime debut, LocalDateTime fin);}