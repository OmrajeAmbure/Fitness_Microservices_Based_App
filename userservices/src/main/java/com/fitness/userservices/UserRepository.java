package com.fitness.userservices;

import com.fitness.userservices.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
    Boolean  existsByEmail(String Email);
}
