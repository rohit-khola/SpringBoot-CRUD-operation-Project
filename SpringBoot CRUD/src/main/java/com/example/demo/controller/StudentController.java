package com.example.demo.controller;

import com.example.demo.entity.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.StudentService;

import java.util.List;

@RequestMapping("/student")
@RestController
public class StudentController {

    private final StudentService studentservice;

    StudentController(StudentService studentservice)
    {
        this.studentservice = studentservice;
    }

    @GetMapping
    public List<Student> getStudent(){
        return studentservice.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable String id)
    {
        return studentservice.getStudentById(id);
    }

    @PostMapping
    public Student save(@RequestBody Student student)
    {
       return studentservice.saveStudent(student);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable String id,@RequestBody Student student)
    {
        return studentservice.updateStudent(id,student);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id)
    {
        studentservice.deleteStudent(id);
    }
}
