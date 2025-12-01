package com.librarymanagementsystem.controller;

import com.librarymanagementsystem.dto.RequestUserDto;
import com.librarymanagementsystem.dto.ResponseStructure;
import com.librarymanagementsystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/save")
    public ResponseEntity<ResponseStructure> saveUser(
            @Valid @RequestBody RequestUserDto requestUserDto) {
        return userService.saveUser(requestUserDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure> findUserById(@PathVariable Long id) {
        return userService.findUserById(id);
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseStructure> getAllUsers() {
        return userService.getAllUsers();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure> deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    @GetMapping("/find")
    public ResponseEntity<ResponseStructure> findByUsername(@RequestParam String username) {
        return userService.aduser(username);
    }
}
