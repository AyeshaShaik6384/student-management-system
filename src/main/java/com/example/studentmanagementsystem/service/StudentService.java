package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // GET ALL STUDENTS
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // ADD STUDENT
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // DELETE STUDENT
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    // UPDATE STUDENT
    public Student updateStudent(Long id, Student updatedStudent) {

        Student student = repository.findById(id).orElse(null);

        if(student != null) {

            student.setName(updatedStudent.getName());
            student.setDepartment(updatedStudent.getDepartment());
            student.setEmail(updatedStudent.getEmail());

            return repository.save(student);
        }

        return null;
    }
}