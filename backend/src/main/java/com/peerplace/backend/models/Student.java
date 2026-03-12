package com.peerplace.backend.models;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "students")
public class Student {
    @Id
    private String studentId;
    private String name;
    private String password;
    @Indexed(unique=true)
    private String email;
    private Integer admissionYear;
    private Double cgpa;
    private List<Double> gpa;
    private String department;
    private List<String> arrears;
    private List<String> activeArrears;

    @CreatedDate
    private LocalDateTime createdAt;

}
