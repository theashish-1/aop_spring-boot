package com.example.crud.Service;

import com.example.crud.Entity.Student;
import com.example.crud.Repository.StudentRepository;
import com.example.crud.dto.StudentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;
    public List<StudentDTO> getAlldata() {
        return studentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
    private StudentDTO convertToDTO(Student student){
        StudentDTO dto = new StudentDTO();
        dto.setUsn(student.getUsn());
        dto.setName(student.getName());
        dto.setDept(student.getDept());
        dto.setMarks(student.getMarks());
        return dto;
    }

    public Student addStudent(Student newStudent) {
        return studentRepository.save(newStudent);
    }
}
