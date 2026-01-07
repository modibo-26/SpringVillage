package com.example.SpringVillage.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Departement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;

    public Departement(String nom) {
        this.nom = nom;
    }

    @OneToMany(mappedBy = "departement")
    private List<Employe> employes;

    public Departement() {}
}
