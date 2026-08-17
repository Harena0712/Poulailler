package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.Pesee;
import com.famille.poussin.repository.PeseeRepository;

@Service
public class PeseeService {

    @Autowired
    private PeseeRepository repo;

    public void save(Pesee Pesee) {
        repo.save(Pesee);
    }

    public List<Pesee> getAll() {
        return repo.findAll();
    }

    public Pesee getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pesee introuvable pour l'id: " + id));
    }

    public void delete(Pesee Pesee) {
        repo.delete(Pesee);
    }
}
