package com.peerplace.backend.models;

import lombok.Data;

import java.time.LocalDateTime;

import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
@Data
@Document(collection = "applications")
public class Application {
    @Id
    private String applicationId;
    @Indexed
    private String studentId;
    @Indexed
    private String driveId;
    private String resumeUrl;
    private Status status;
    @CreatedDate
    private LocalDateTime createdAt;

    public enum Status {
        ACCEPT, REJECT, PENDING;
    }
}
