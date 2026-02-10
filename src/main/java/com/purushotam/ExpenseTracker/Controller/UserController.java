package com.purushotam.ExpenseTracker.Controller;

import com.purushotam.ExpenseTracker.DTO.UserDTO;
import com.purushotam.ExpenseTracker.Services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(path = "/profiles")
    public ResponseEntity<List<UserDTO>> getAllUserProfiles(){
        return ResponseEntity.ok(userService.getAllUserProfiles());
    }

    @GetMapping(path = "/profile/{id}")
    public ResponseEntity<UserDTO> getUserProfile(@PathVariable(name = "id") Long userId){
        return ResponseEntity.status(HttpStatus.FOUND).body(userService.getUserProfile(userId));
    }

    @PostMapping(path = "/register")
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO newUser){
        return ResponseEntity.ok(userService.createNewUser(newUser));
    }

    @PutMapping(path = "/profile/{id}")
    public ResponseEntity<UserDTO> updateUserProfile(@PathVariable(name = "id") Long userId,@RequestBody Map<String, Object> updateUser){
        return ResponseEntity.status(HttpStatus.FOUND).body(userService.updateUserProfile(userId,updateUser));
    }
}
