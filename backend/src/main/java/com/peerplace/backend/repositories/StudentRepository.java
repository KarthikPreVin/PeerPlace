package com.peerplace.backend.repositories;

import com.peerplace.backend.models.Student;

import java.util.Optional;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends MongoRepository<Student,String> {
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
    List<Student> findByCgpaGreaterThanEqual(double minCgpa);
    List<Student> findByActiveArrearsIsEmpty();
    List<Student> findByAdmissionYear(Integer admissionYear);
    List<Student> findByDepartment(String department);
}
