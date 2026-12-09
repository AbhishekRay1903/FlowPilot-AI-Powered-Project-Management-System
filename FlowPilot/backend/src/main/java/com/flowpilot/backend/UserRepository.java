package com.flowpilot.backend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    //     That's it! Spring Boot will automatically generate the code 
    // for saving, deleting, and finding users behind the scenes.
}