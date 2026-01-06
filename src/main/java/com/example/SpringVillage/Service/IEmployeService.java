package com.example.SpringVillage.Service;

import com.example.SpringVillage.Entity.Employe;

import java.util.List;

public interface IEmployeService {
    List<Employe> getAllEmployes();

    Employe getEmployeById(int id);

    Employe saveEmploye(Employe employe);

    Employe updateEmploye(int id, Employe employe);

    void deleteEmploye(int id);
}
