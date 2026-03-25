package com.peerplace.backend.repositories;

import com.peerplace.backend.models.Drive;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriveRepository extends MongoRepository<Drive, String>{
    List<Drive> findByCompanyId(String companyId);
    List<Drive> findByDriveActiveTrueAndApprovalStatusTrue();
    List<Drive> findByApprovalStatus(Boolean approvalStatus);
}
