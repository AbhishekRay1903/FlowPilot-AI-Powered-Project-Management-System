package com.flowpilot.backend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    // Custom query to find all projects belonging to a specific user ID
    List<Project> findByUserId(Long userId);
}