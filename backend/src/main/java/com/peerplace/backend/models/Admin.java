package com.peerplace.backend.models;
import lombok.Data;
import java.time.LocalDateTime;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "admins")
public class Admin {
    @Id
    private String adminId;
    private String name;
    private String password;
    @Indexed(unique=true)
    private String email;

    @CreatedDate
    private LocalDateTime createdAt;
}
