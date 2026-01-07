package com.example.SpringVillage.Repository;

import com.example.SpringVillage.Entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {
}
