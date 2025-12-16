package com.example.demo.repository;

import com.example.demo.model.Infirmier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InfirmierRepository extends JpaRepository<Infirmier, Long> {
}
