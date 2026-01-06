package com.example.SpringVillage.Service;

import com.example.SpringVillage.Entity.Employe;
import com.example.SpringVillage.Repository.EmployeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService implements IEmployeService {

    final EmployeRepository repository;

    public EmployeService(EmployeRepository repository) {
        this.repository = repository;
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
    public void deleteEmploye(int id) {
        repository.deleteById(id);
    }

}
