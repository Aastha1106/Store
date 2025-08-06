package com.students.intern.entity;

import com.students.intern.enums.InternEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "students")
@Getter
@Setter
public class Intern {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "student_roll_no")
    private Long rollNo;

    @Column(name = "student_name", nullable = false)
    private String name;

    @Column(name = "student_branch", nullable = false)
    private String branch;

    @Column(name = "student_percentage", nullable = false)
    private Double percentage;

    @Enumerated(EnumType.STRING)
    @Column(name = "student_status", nullable = false)
    private InternEnum status;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}


// create and update date ...

