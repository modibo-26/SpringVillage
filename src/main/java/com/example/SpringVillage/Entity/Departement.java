package com.example.SpringVillage.Entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Departement {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;

    @OneToMany(mappedBy = "departement")
    private List<Employe> employes;

    public Departement() {}
}
