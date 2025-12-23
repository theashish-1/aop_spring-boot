package com.example.crud.Controller;

import com.example.crud.Entity.Student;
import com.example.crud.Service.StudentService;
import com.example.crud.dto.StudentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class StudentController {

    @Autowired
    StudentService studentService;



    @GetMapping("/students")
    public ResponseEntity<List<StudentDTO>> getData(){
        List<StudentDTO> students = studentService.getAlldata();
        return ResponseEntity.ok(students);
    }

    @PostMapping("/addStudent")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        Student newStudent = studentService.addStudent(student);


        return new ResponseEntity<Student> (newStudent,HttpStatus.CREATED);

    }


}
