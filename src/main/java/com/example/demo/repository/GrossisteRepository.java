package com.example.demo.repository;

import com.example.demo.model.Grossiste;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrossisteRepository extends JpaRepository<Grossiste, Long> {
}