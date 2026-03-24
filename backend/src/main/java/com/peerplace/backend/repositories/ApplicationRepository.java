package com.peerplace.backend.repositories;

import com.peerplace.backend.models.Application;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends MongoRepository<Application, String> {
    List<Application> findByStudentId(String studentId);
    List<Application> findByDriveId(String driveId);
    boolean existsByStudentIdAndDriveId(String studentId, String driveId);
}