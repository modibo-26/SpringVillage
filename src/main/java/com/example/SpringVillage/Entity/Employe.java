package com.example.SpringVillage.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;
    private String prenom;
    private double salaireActuel;
    private LocalDate dateEmbauche;

    @ManyToOne
    @JoinColumn(name = "departement_id")
    private Departement departement;

    public Employe() {}

    public Employe(String nom, String prenom, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.salaireActuel = salaire;
        this.dateEmbauche = LocalDate.now();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public double getSalaire() {
        return salaireActuel;
    }

    public void setSalaire(double salaire) {
        this.salaireActuel = salaire;
    }

    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }

    public void setDateEmbauche(LocalDate dateEmbauche) {
        this.dateEmbauche = dateEmbauche;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }
}
