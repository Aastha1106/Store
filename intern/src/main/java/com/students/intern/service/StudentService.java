package com.students.intern.service;

import com.students.intern.dto.request.StudentRequestDTO;
import com.students.intern.dto.response.StudentResponseDTO;
import com.students.intern.entity.Intern;
import com.students.intern.exception.StudentNotFoundException;
import com.students.intern.mapper.StudentMapper;
import com.students.intern.repository.InternRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final InternRepository internRepository;
    private final StudentMapper studentMapper;
    public static final Logger logger = LoggerFactory.getLogger(StudentService.class);



    public StudentService(InternRepository internRepository, StudentMapper studentMapper) {
        this.internRepository = internRepository;
        this.studentMapper = studentMapper;
    }

    public List<StudentResponseDTO> getAllStudents() {
        return internRepository.findAll().stream().map(studentMapper::toDTO).collect(Collectors.toList());
    }

    public StudentResponseDTO getStudent(Long rollNo) {
        Intern intern = internRepository.findById(rollNo).orElseThrow(() -> new StudentNotFoundException("student not found  by id " + rollNo));
        return studentMapper.toDTO(intern);
    }

    @Transactional
    public StudentResponseDTO createStudent(StudentRequestDTO dto) {
        try {
            Intern internEntity = studentMapper.toEntity(dto);
            Intern saved = internRepository.save(internEntity);
            return studentMapper.toDTO(saved);
        } catch (Exception e) {
            logger.error("Error while creating student: {}", dto, e);
            throw e;
        }
    }

    public StudentResponseDTO updateStudent(Long rollNo, StudentRequestDTO dto) {
        Intern existing = internRepository.findById(rollNo).orElseThrow(() -> new StudentNotFoundException("student not found by id " + rollNo));
        studentMapper.updateEntityFromDto(dto, existing);
        Intern updated = internRepository.save(existing);
        return studentMapper.toDTO(updated);
    }

    public void deleteStudent(Long rollNo) {
        if (!internRepository.existsById(rollNo)) {
            throw new StudentNotFoundException("student not found by id " + rollNo);
        }
        internRepository.deleteById(rollNo);
    }
}




