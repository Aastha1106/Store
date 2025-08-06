package com.students.intern.dto.request;

import com.students.intern.enums.InternEnum;
import lombok.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Getter
@Setter
public class StudentRequestDTO {
    @NotBlank(message = "Name is required")
    private String name;
    @NotNull(message = "Roll number is required")
    private Long rollNo;
    @NotBlank(message = "Branch is required")
    private String branch;
    @Min(value = 0, message = "Percentage must be at least 0")
    @Max(value = 100, message = "Percentage must be less than or equal to 100")
    private float percentage;
    @NotNull(message = "Status must be provided")
    private InternEnum status;
    @NotNull(message = "Date is required")
    private LocalDateTime createdAt;
    @NotNull(message = "Date is required")
    private LocalDateTime updatedAt;

}
