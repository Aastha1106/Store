package com.students.intern.mapper;

import com.students.intern.dto.request.RequestDTO;
import com.students.intern.dto.response.ResponseDTO;
import com.students.intern.entity.Address;
import com.students.intern.entity.Students;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface Student1Mapper {
    Students toEntity(RequestDTO dto);

    @Mapping(source = "branch", target = "branch")

    ResponseDTO toDTO(Students students);

    @Mapping(source = "addresses", target = "addresses")
    ResponseDTO toResponseDTO(Students student);

    void updateEntityFromDto(RequestDTO dto, @MappingTarget Students existing);

    List<RequestDTO.AddressDTO> addressSetToDtoList(Set<Address> addresses);

    List<Address> addressDtoListToSet(List<RequestDTO.AddressDTO> dtos);
}

