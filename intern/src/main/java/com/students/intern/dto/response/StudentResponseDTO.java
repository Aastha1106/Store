package com.students.intern.dto.response;

import com.students.intern.enums.InternEnum;
import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
public class StudentResponseDTO {

    private Long rollNo;
    private String name;
    private String branch;
    private float percentage;
    private InternEnum status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

