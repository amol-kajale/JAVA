package com.learinig.SpringSecurityApp.service;

import com.learinig.SpringSecurityApp.model.Student;
import com.learinig.SpringSecurityApp.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepo studenRepo;
    public List<Student> getStudents() {
        return studenRepo.getStudents();
    }

    public Student createStudents(Student student) {
        return studenRepo.createStudents(student);
    }
}
