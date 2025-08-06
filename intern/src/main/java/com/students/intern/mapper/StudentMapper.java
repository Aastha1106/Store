package com.students.intern.mapper;

import com.students.intern.dto.request.StudentRequestDTO;
import com.students.intern.dto.response.StudentResponseDTO;
import com.students.intern.entity.Intern;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Intern toEntity(StudentRequestDTO dto);

    StudentResponseDTO toDTO(Intern intern);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(StudentRequestDTO dto, @MappingTarget Intern entity);
}
