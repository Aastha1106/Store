package com.students.intern.dto.request;

import lombok.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Getter
@Setter
public class RequestDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Branch cannot be blank")
    private String branch;

    // ✅ Use plural naming for list of addresses
    private List<AddressDTO> addresses;

    private List<Long> courseIds;

    @Getter
    @Setter
    public static class AddressDTO {
        private String city;
        private String addresstype;
    }

    @Getter
    @Setter
    public static class CourseDTO {
        private Long id;
        private String title;
    }
}
