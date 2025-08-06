package com.students.intern.service;

import com.students.intern.dto.request.RequestDTO;
import com.students.intern.dto.response.ResponseDTO;
import com.students.intern.entity.Address;
import com.students.intern.entity.Course;
import com.students.intern.entity.Students;
import com.students.intern.exception.StudentNotFoundException;
import com.students.intern.mapper.Student1Mapper;
import com.students.intern.repository.AddressRepository;
import com.students.intern.repository.CourseRepository;
import com.students.intern.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class Student1Service {

    private final StudentRepository studentRepository;
    private final AddressRepository addressRepository;
    private final CourseRepository courseRepository;
    private final Student1Mapper student1Mapper;
    public Student1Service(StudentRepository studentRepository, AddressRepository addressRepository, CourseRepository courseRepository, Student1Mapper student1Mapper) {
        this.studentRepository = studentRepository;
        this.addressRepository = addressRepository;
        this.courseRepository = courseRepository;
        this.student1Mapper = student1Mapper;
    }
    public List<ResponseDTO> getAllStudents() {
        return studentRepository.findAll().stream().map(this::mapToDTO).toList();
    }
    public ResponseDTO getStudentById(Long id) {
        return mapToDTO(findStudent(id));
    }
    public ResponseDTO saveStudent(RequestDTO dto) {
        Students student = new Students();
        student.setName(dto.getName());
        student.setBranch(dto.getBranch());
        student.setAddresses(mapAddresses(dto, student));
        student.setCourses(fetchCourses(dto));
        return mapToDTO(studentRepository.save(student));
    }
    @Transactional
    public ResponseDTO updateStudent(Long id, RequestDTO dto) {
        Students student = findStudent(id);
        if (dto.getName() != null) student.setName(dto.getName());
        if (dto.getBranch() != null) student.setBranch(dto.getBranch());
        student.getAddresses().clear();
        student.getAddresses().addAll(mapAddresses(dto, student));
        student.setCourses(fetchCourses(dto));
        return mapToDTO(studentRepository.save(student));
    }
    public void deleteStudent(Long id) {
        studentRepository.delete(findStudent(id));
    }
    private Students findStudent(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(" Student Not found by Id : " + id));
    }
    private Set<Address> mapAddresses(RequestDTO dto, Students student) {
        return dto.getAddresses() == null ? Set.of() : dto.getAddresses().stream().map(a -> {
            Address addr = new Address();
            addr.setCity(a.getCity());
            addr.setAddresstype(a.getAddresstype());
            addr.setStudent(student);
            return addr;
        }).collect(Collectors.toSet());
    }
    private Set<Course> fetchCourses(RequestDTO dto) {
        return dto.getCourseIds() == null ? Set.of() : new HashSet<>(courseRepository.findAllById(dto.getCourseIds()));
    }
    private ResponseDTO mapToDTO(Students student) {
        ResponseDTO dto = student1Mapper.toDTO(student);
        if (student.getCourses() != null)
            dto.setCourseTitles(student.getCourses().stream().map(Course::getTitle).toList());
        return dto;
    }
}


