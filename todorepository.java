package com.example.todo;

import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface todorepository extends JpaRepository<todo, Long> {
}
