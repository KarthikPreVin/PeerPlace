package com.peerplace.backend.models;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "drives")
public class Drive {
    @Id
    private String driveId;
    @Indexed 
    private String companyId;
    private Boolean approvalStatus;
    private Boolean driveActive;
    private String jobDescription;
    private List<String> skills;
    private String salary;
    private JobType jobType;
    private LocalDateTime endDate;
    private Requirement requirement;
    @CreatedDate
    private LocalDateTime createdAt;

    public enum JobType {
        INTERN, FULLTIME;
    }

    @Data
    public static class Requirement{
        private Double minCgpa;
        private List<Integer> years;
        private List<String> departments;
        private Boolean noHistoryArrears;
        private Boolean noStandingArrears;
    }
}
