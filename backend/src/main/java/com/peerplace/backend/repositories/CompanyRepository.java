package com.peerplace.backend.repositories;

import com.peerplace.backend.models.Company;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends MongoRepository<Company, String> {
    Optional<Company> findByEmail(String email);
    boolean existsByEmail(String email);
    List<Company> findByApprovalStatus(Boolean approvalStatus);
}
