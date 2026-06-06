package com.example.testspringboot.controller;

import com.example.testspringboot.models.Student;
import com.example.testspringboot.repositories.CourseRepository;
import com.example.testspringboot.repositories.StuddentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
//بتخلي الرتين ففاليو من كل القيم تنعرض في المتصقح
@RestController
public class StudentController {
// بتعمل الـ object وحطه هان
@Autowired
StuddentRepository studdentRepository;
//بتربط الـ URL بالـ method
    @RequestMapping("/showall")
    public  String showall() {
       List<Student> students = studdentRepository.findAll();
       String str ="";
       for (Student student : students) {
           str += student + "<br>";
       }
    return str;
    }
}