package com.example.StudyNotion.Controller;

import com.example.StudyNotion.dto.UserDto;
import com.example.StudyNotion.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/onboard")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/user")
    public ResponseEntity<?> createUserController(
            @RequestBody UserDto userDto) {

        if (userDto.getName() == null || userDto.getName().isEmpty()) {
            return ResponseEntity.badRequest().body("Name must not be empty");
        }

        UserDto savedUser = userService.saveUserService(userDto);

        return ResponseEntity.ok(savedUser);
    }
}