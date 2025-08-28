package com.fitness.userservices.Controller;

import com.fitness.userservices.Services.UserServices;
import com.fitness.userservices.dto.RegisterRequest;
import com.fitness.userservices.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
    private UserServices userServices;
    @GetMapping("/{userid}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String userid){
        return ResponseEntity.ok(userServices.getUserProfile(userid));
    }
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request){
        return ResponseEntity.ok(userServices.register(request));
    }
    @GetMapping("/{userid}/validate")
    public ResponseEntity<Boolean> validateUser(@PathVariable String userid){
        return ResponseEntity.ok(userServices.existByUserId(userid));
    }
}
