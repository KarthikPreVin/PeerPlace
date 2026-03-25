package com.peerplace.backend.models;
import lombok.Data;
import java.time.LocalDateTime;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "companies")
public class Company {
    @Id
    private String companyId;
    private String name;
    private String password;
    private Boolean approvalStatus;
    @Indexed(unique=true)
    private String email;
    private String phone;
    private String description;
    private String logoUrl;

    
    @CreatedDate
    private LocalDateTime createdAt;

}
