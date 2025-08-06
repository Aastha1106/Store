package com.students.intern.advise;
import com.students.intern.dto.response.CommonResponse;
import com.students.intern.exception.CourseNotFoundException;
import com.students.intern.exception.StudentNotFoundException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<CommonResponse> handleStudentNotFound(StudentNotFoundException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(CommonResponse.error(e.getMessage()));
    }
     @ExceptionHandler(CourseNotFoundException.class)
        public ResponseEntity<CommonResponse> handleCourseNotFound(CourseNotFoundException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(CommonResponse.error(e.getMessage()));
        }
    }




