package com.learinig.SpringSecurityApp.repo;

import com.learinig.SpringSecurityApp.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {

    public List<Student> students = new ArrayList<>(List.of(new Student(1, "Amol", 80), new Student(2, "Harsh", 50)));

    public List<Student> getStudents() {
        return students;
    }

    public Student createStudents(Student student) {
        students.add(student);
        return student;
    }
}
