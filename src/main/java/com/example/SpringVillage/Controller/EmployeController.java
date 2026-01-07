package com.example.SpringVillage.Controller;

import com.example.SpringVillage.Entity.Departement;
import com.example.SpringVillage.Entity.Employe;
import com.example.SpringVillage.Service.EmployeService;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employes")
public class EmployeController{

    private final EmployeService service;

    public EmployeController(EmployeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employe> getAllEmployes() {
        return service.getAllEmployes();
    }

//    @PostAuthorize("returnObject.username == authentication.principal.username")
    @GetMapping("/{id}")
    public Employe getById(@PathVariable int id) {
        return service.getEmployeById(id);
    }

    @PutMapping("/{id}")
    public Employe updateEmploye(@PathVariable int id, @RequestBody Employe employe) {
        return service.updateEmploye(id, employe);
    }

    @PutMapping("/{id}/departement")
    public Employe setDepartement(@PathVariable int id, @RequestBody String nom) {
        return service.changeDepartement(id, nom);
    }

    @PostMapping
    public Employe create(@RequestBody Employe employe) {
        return service.saveEmploye(employe);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteEmploye(id);
    }



}
