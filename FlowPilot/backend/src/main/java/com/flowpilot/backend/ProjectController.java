package com.flowpilot.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/user/{userId}")
    public Project createProject(@PathVariable Long userId, @RequestBody Project project) {
        // 1. Find the user in the database
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // 2. Assign the project to the user
        project.setUser(user);
        
        // 3. Save the project
        return projectRepository.save(project);
    }

    @GetMapping("/user/{userId}")
    public List<Project> getUserProjects(@PathVariable Long userId) {
        return projectRepository.findByUserId(userId);
    }
}