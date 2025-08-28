package com.fitness.userservices.Services;

import com.fitness.userservices.UserRepository;
import com.fitness.userservices.dto.RegisterRequest;
import com.fitness.userservices.dto.UserResponse;
import com.fitness.userservices.models.User;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class UserServices {
    private final UserRepository repository;

    public UserResponse register(RegisterRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("User Email Already exists...!");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstname(request.getFirstname());
        user.setLastname(request.getLastname());
        user.setPassword(request.getPassword());

        // Save the user
        User saveduser = repository.save(user);

        // Map to response
        UserResponse userresponse = new UserResponse();
        userresponse.setId(saveduser.getId());
        userresponse.setEmail(saveduser.getEmail());
        userresponse.setPassword(saveduser.getPassword());
        userresponse.setFirstname(saveduser.getFirstname());
        userresponse.setLastname(saveduser.getLastname());
        userresponse.setCreatedAt(saveduser.getCreatedAt());
        userresponse.setUpdateAt(saveduser.getUpdateAt());

        return userresponse;
    }

    public UserResponse getUserProfile(String userid) {
        User user = repository.findById(userid)
                .orElseThrow(()-> new RuntimeException("User Not Found"));
        UserResponse userresponse = new UserResponse();
        // Map to response
        userresponse.setId(user.getId());
        userresponse.setEmail(user.getEmail());
        userresponse.setPassword(user.getPassword());
        userresponse.setFirstname(user.getFirstname());
        userresponse.setLastname(user.getLastname());
        userresponse.setCreatedAt(user.getCreatedAt());
        userresponse.setUpdateAt(user.getUpdateAt());

        return userresponse;
    }

    public Boolean existByUserId(String userid) {
        log.info("Calling User Service fro {}",userid);
        return repository.existsById(userid);
    }
}
