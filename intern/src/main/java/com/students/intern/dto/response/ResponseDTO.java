package com.students.intern.dto.response;
import com.students.intern.dto.request.RequestDTO;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class ResponseDTO {
    private long id;
    private String name;
    private String code;
    private String branch;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<String> courseTitles;
    private List<RequestDTO.AddressDTO> addresses;
}
