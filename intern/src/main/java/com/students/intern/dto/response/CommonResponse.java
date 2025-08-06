package com.students.intern.dto.response;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommonResponse {
    private  String message;
    private String status;
    public CommonResponse(String message, String status) {
        this.message = message;
        this.status = status;
    }
    public CommonResponse success(String message) {
        return new CommonResponse("success", message);
    }
    public static CommonResponse error(String message) {
        return new CommonResponse("error", message);
    }
    public String ToJson() {
        try{
            return new ObjectMapper().writeValueAsString(this);
        } catch (Exception e) {
            return "{\"message\": \"Error converting to JSON\"}";
        }

    }
}
