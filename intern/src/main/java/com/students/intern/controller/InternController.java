package com.students.intern.controller;

import com.students.intern.dto.request.StudentRequestDTO;
import com.students.intern.dto.response.StudentResponseDTO;
import com.students.intern.service.StudentService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/students")
public class InternController {

    private final StudentService studentService;

    public InternController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentResponseDTO> getAllStudents() {
        return studentService.getAllStudents();

    }
    @GetMapping("/{rollNo}")
    public StudentResponseDTO getStudent(@PathVariable Long rollNo) {
        return studentService.getStudent(rollNo);
    }

    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO studentRequestDTO) {
        StudentResponseDTO savedStudent = studentService.createStudent(studentRequestDTO);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    @PutMapping("/{rollNo}")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Long rollNo, @RequestBody StudentRequestDTO dto) {
        return ResponseEntity.ok(studentService.updateStudent(rollNo, dto));
    }

    @DeleteMapping("/{rollNo}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long rollNo) {
        studentService.deleteStudent(rollNo);
        return ResponseEntity.ok("Student deleted successfully");
    }
}






