package com.students.intern.mapper;

import com.students.intern.dto.request.RequestDTO;
import com.students.intern.dto.response.ResponseDTO;
import com.students.intern.entity.Address;
import com.students.intern.entity.Students;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-06T12:53:42+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.7 (Oracle Corporation)"
)
@Component
public class Student1MapperImpl implements Student1Mapper {

    @Override
    public Students toEntity(RequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Students students = new Students();

        students.setName( dto.getName() );
        students.setBranch( dto.getBranch() );
        students.setAddresses( addressDTOListToAddressSet( dto.getAddresses() ) );

        return students;
    }

    @Override
    public ResponseDTO toDTO(Students students) {
        if ( students == null ) {
            return null;
        }

        ResponseDTO responseDTO = new ResponseDTO();

        responseDTO.setBranch( students.getBranch() );
        if ( students.getId() != null ) {
            responseDTO.setId( students.getId() );
        }
        responseDTO.setName( students.getName() );
        responseDTO.setCode( students.getCode() );
        responseDTO.setCreatedAt( students.getCreatedAt() );
        responseDTO.setUpdatedAt( students.getUpdatedAt() );
        responseDTO.setAddresses( addressSetToDtoList( students.getAddresses() ) );

        return responseDTO;
    }

    @Override
    public ResponseDTO toResponseDTO(Students student) {
        if ( student == null ) {
            return null;
        }

        ResponseDTO responseDTO = new ResponseDTO();

        responseDTO.setAddresses( addressSetToDtoList( student.getAddresses() ) );
        if ( student.getId() != null ) {
            responseDTO.setId( student.getId() );
        }
        responseDTO.setName( student.getName() );
        responseDTO.setCode( student.getCode() );
        responseDTO.setBranch( student.getBranch() );
        responseDTO.setCreatedAt( student.getCreatedAt() );
        responseDTO.setUpdatedAt( student.getUpdatedAt() );

        return responseDTO;
    }

    @Override
    public void updateEntityFromDto(RequestDTO dto, Students existing) {
        if ( dto == null ) {
            return;
        }

        existing.setName( dto.getName() );
        existing.setBranch( dto.getBranch() );
        if ( existing.getAddresses() != null ) {
            Set<Address> set = addressDTOListToAddressSet( dto.getAddresses() );
            if ( set != null ) {
                existing.getAddresses().clear();
                existing.getAddresses().addAll( set );
            }
            else {
                existing.setAddresses( null );
            }
        }
        else {
            Set<Address> set = addressDTOListToAddressSet( dto.getAddresses() );
            if ( set != null ) {
                existing.setAddresses( set );
            }
        }
    }

    @Override
    public List<RequestDTO.AddressDTO> addressSetToDtoList(Set<Address> addresses) {
        if ( addresses == null ) {
            return null;
        }

        List<RequestDTO.AddressDTO> list = new ArrayList<RequestDTO.AddressDTO>( addresses.size() );
        for ( Address address : addresses ) {
            list.add( addressToAddressDTO( address ) );
        }

        return list;
    }

    @Override
    public List<Address> addressDtoListToSet(List<RequestDTO.AddressDTO> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Address> list = new ArrayList<Address>( dtos.size() );
        for ( RequestDTO.AddressDTO addressDTO : dtos ) {
            list.add( addressDTOToAddress( addressDTO ) );
        }

        return list;
    }

    protected Address addressDTOToAddress(RequestDTO.AddressDTO addressDTO) {
        if ( addressDTO == null ) {
            return null;
        }

        Address address = new Address();

        address.setCity( addressDTO.getCity() );
        address.setAddresstype( addressDTO.getAddresstype() );

        return address;
    }

    protected Set<Address> addressDTOListToAddressSet(List<RequestDTO.AddressDTO> list) {
        if ( list == null ) {
            return null;
        }

        Set<Address> set = new LinkedHashSet<Address>( Math.max( (int) ( list.size() / .75f ) + 1, 16 ) );
        for ( RequestDTO.AddressDTO addressDTO : list ) {
            set.add( addressDTOToAddress( addressDTO ) );
        }

        return set;
    }

    protected RequestDTO.AddressDTO addressToAddressDTO(Address address) {
        if ( address == null ) {
            return null;
        }

        RequestDTO.AddressDTO addressDTO = new RequestDTO.AddressDTO();

        addressDTO.setCity( address.getCity() );
        addressDTO.setAddresstype( address.getAddresstype() );

        return addressDTO;
    }
}
