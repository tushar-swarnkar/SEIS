package com.potato.SEIS.Controller;

import com.potato.SEIS.DTO.RegisterRequest;
import com.potato.SEIS.DTO.UserResponse;
import com.potato.SEIS.Entity.User;
import com.potato.SEIS.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    @Autowired
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User createdUser = userService.createUser(user);

        UserResponse response = new UserResponse();
        response.setId(createdUser.getId());
        response.setName(createdUser.getName());
        response.setEmail(createdUser.getEmail());
        response.setCreatedAt(createdUser.getCreatedAt());

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
