package com.famille.poussin.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "mortalite")
public class Mortalite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idLot")
    private Lot lot;

    @Column(name = "date")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime date;

    @Column(name = "nombre")
    private int nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCause")
    private CauseMortalite cause;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    public Mortalite() {}

    public Mortalite(Lot lot, LocalDateTime date, int nombre, CauseMortalite cause, String notes) {
        this.lot = lot;
        this.date = date;
        this.nombre = nombre;
        this.cause = cause;
        this.notes = notes;
    }

    public Mortalite(int id, Lot lot, LocalDateTime date, int nombre, CauseMortalite cause, String notes) {
        this.id = id;
        this.lot = lot;
        this.date = date;
        this.nombre = nombre;
        this.cause = cause;
        this.notes = notes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public int getNombre() { return nombre; }
    public void setNombre(int nombre) { this.nombre = nombre; }

    public CauseMortalite getCause() { return cause; }
    public void setCause(CauseMortalite cause) { this.cause = cause; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
