package com.example.demo.service;

import com.example.demo.entity.Student;
import org.springframework.stereotype.Service;
import com.example.demo.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentrepository;

    StudentService(StudentRepository studentrepository)
    {
        this.studentrepository = studentrepository;
    }

    public Student saveStudent(Student student)
    {
        return studentrepository.save(student);
    }

    public List<Student> getAllStudents()
    {
        return studentrepository.findAll();
    }

    public Student getStudentById(String id)
    {
        return studentrepository.findById(id).orElseThrow();
    }

    public Student updateStudent(String id,Student student)
    {
        Student existOne = getStudentById(id);

        existOne.setName(student.getName());
        existOne.setCourse(student.getCourse());
        existOne.setDepartment(student.getDepartment());

        return saveStudent(existOne);
    }

    public void deleteStudent(String id)
    {
        studentrepository.deleteById(id);
    }
}
