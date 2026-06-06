package com.example.testspringboot.repositories;

import com.example.testspringboot.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StuddentRepository extends JpaRepository<Student, Integer> {
}
