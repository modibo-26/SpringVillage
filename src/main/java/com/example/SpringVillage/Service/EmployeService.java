package com.example.SpringVillage.Service;

import com.example.SpringVillage.Entity.Departement;
import com.example.SpringVillage.Entity.Employe;
import com.example.SpringVillage.Repository.DepartementRepository;
import com.example.SpringVillage.Repository.EmployeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService implements IEmployeService {

    final EmployeRepository repository;

    final DepartementRepository departementRepository;

    public EmployeService(EmployeRepository repository, DepartementRepository departementRepository) {
        this.repository = repository;
        this.departementRepository = departementRepository;
    }

    @Override
    public List<Employe> getAllEmployes() {
        return repository.findAll();
    }
    @Override
    public Employe getEmployeById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Employe saveEmploye(Employe employe) {
        return repository.save(employe);
    }

    @Override
    public Employe updateEmploye(int id, Employe employe) {
        Employe emp = getEmployeById(id);
        emp.setNom(employe.getNom());
        emp.setPrenom(employe.getPrenom());
        emp.setSalaire(employe.getSalaire());
        saveEmploye(emp);
        return emp;
    };

    @Override
    public Employe changeDepartement(int id, String nom) {
        Employe emp = getEmployeById(id);
        Departement departement = departementRepository.findByNom(nom)
                .orElseThrow(() -> new RuntimeException("Département non trouvé"));
        emp.setDepartement(departement);
        return repository.save(emp);
    };


    @Override
    public void deleteEmploye(int id) {
        repository.deleteById(id);
    }

}
