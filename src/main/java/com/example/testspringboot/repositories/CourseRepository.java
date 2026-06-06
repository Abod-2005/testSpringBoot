package com.example.testspringboot.repositories;

import com.example.testspringboot.models.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}
