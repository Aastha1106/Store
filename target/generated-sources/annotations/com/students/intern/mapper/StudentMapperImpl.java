package com.students.intern.mapper;

import com.students.intern.dto.request.StudentRequestDTO;
import com.students.intern.dto.response.StudentResponseDTO;
import com.students.intern.entity.Intern;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-06T12:53:42+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.7 (Oracle Corporation)"
)
@Component
public class StudentMapperImpl implements StudentMapper {

    @Override
    public Intern toEntity(StudentRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Intern intern = new Intern();

        intern.setRollNo( dto.getRollNo() );
        intern.setName( dto.getName() );
        intern.setBranch( dto.getBranch() );
        intern.setPercentage( (double) dto.getPercentage() );
        intern.setStatus( dto.getStatus() );

        return intern;
    }

    @Override
    public StudentResponseDTO toDTO(Intern intern) {
        if ( intern == null ) {
            return null;
        }

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();

        studentResponseDTO.setRollNo( intern.getRollNo() );
        studentResponseDTO.setName( intern.getName() );
        studentResponseDTO.setBranch( intern.getBranch() );
        if ( intern.getPercentage() != null ) {
            studentResponseDTO.setPercentage( intern.getPercentage().floatValue() );
        }
        studentResponseDTO.setStatus( intern.getStatus() );
        studentResponseDTO.setCreatedAt( intern.getCreatedAt() );
        studentResponseDTO.setUpdatedAt( intern.getUpdatedAt() );

        return studentResponseDTO;
    }

    @Override
    public void updateEntityFromDto(StudentRequestDTO dto, Intern entity) {
        if ( dto == null ) {
            return;
        }

        entity.setRollNo( dto.getRollNo() );
        entity.setName( dto.getName() );
        entity.setBranch( dto.getBranch() );
        entity.setPercentage( (double) dto.getPercentage() );
        entity.setStatus( dto.getStatus() );
    }
}
