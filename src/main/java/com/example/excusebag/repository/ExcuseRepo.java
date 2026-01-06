package com.example.excusebag.repository;

import com.example.excusebag.Model.Excuse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExcuseRepo extends JpaRepository<Excuse, Long> {
    List<Excuse> findByCategoryIgnoreCase(String category);
}
