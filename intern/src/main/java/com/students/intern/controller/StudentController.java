package com.students.intern.controller;
import com.students.intern.dto.request.RequestDTO;
import com.students.intern.dto.response.ResponseDTO;
import com.students.intern.entity.Course;
import com.students.intern.exception.CourseNotFoundException;
import com.students.intern.repository.CourseRepository;
import com.students.intern.service.Student1Service;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final Student1Service student1Service;
    private final CourseRepository courseRepository;
    public StudentController(Student1Service student1Service, CourseRepository courseRepository) {
        this.student1Service = student1Service;
        this.courseRepository = courseRepository;
    }
    @GetMapping
    public ResponseEntity<?> getStudents(@RequestParam(required = false) Long id) {
        return ResponseEntity.ok(id != null ? student1Service.getStudentById(id) : student1Service.getAllStudents());
    }
    @PostMapping
    public ResponseEntity<ResponseDTO> saveStudent(@Valid @RequestBody RequestDTO dto) {
        return new ResponseEntity<>(student1Service.saveStudent(dto), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO> updateStudent(@PathVariable Long id, @Valid @RequestBody RequestDTO dto) {
        return ResponseEntity.ok(student1Service.updateStudent(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        student1Service.deleteStudent(id);
        return ResponseEntity.ok("Student with id " + id + " deleted successfully.");
    }
    @PostMapping("/courses")
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        if (course.getTitle() == null || course.getTitle().isBlank())
            return ResponseEntity.badRequest().build();
        return new ResponseEntity<>(courseRepository.save(course), HttpStatus.CREATED);
    }
    @GetMapping("/courses")
    public ResponseEntity<List<RequestDTO.CourseDTO>> getAllCourses() {
        List<RequestDTO.CourseDTO> dtoList = courseRepository.findAll().stream().map(c -> {
            RequestDTO.CourseDTO dto = new RequestDTO.CourseDTO();
            dto.setId(c.getId());
            dto.setTitle(c.getTitle());
            return dto;
        }).toList();
        return ResponseEntity.ok(dtoList);
    }
    @DeleteMapping("/courses/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new CourseNotFoundException("Course not found with id " + id));
        courseRepository.delete(course);
        return ResponseEntity.ok("Course with id " + id + " deleted successfully.");
    }
}





