package com.librarymanagementsystem.service;

import com.librarymanagementsystem.dto.RequestUserDto;
import com.librarymanagementsystem.dto.ResponseDelete;
import com.librarymanagementsystem.dto.ResponseDto;
import com.librarymanagementsystem.dto.ResponseStructure;
import com.librarymanagementsystem.entity.Users;
import com.librarymanagementsystem.exceptions.DatabaseIsEmpty;
import com.librarymanagementsystem.exceptions.UserIdNotFoundException;
import com.librarymanagementsystem.mapper.UserToDtoMapper;
import com.librarymanagementsystem.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public ResponseEntity<ResponseStructure> saveUser(@Valid RequestUserDto requestUserDto) {

        // Convert DTO → Entity only once
        Users user = UserToDtoMapper.dtoToUser(requestUserDto);

        // Check username exists
        if (userRepository.existsByUserName(user.getUserName())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT) // 409 is correct code
                    .body(new ResponseStructure(
                            "Username is already taken",
                            HttpStatus.CONFLICT.value(),
                            null
                    ));
        }

        // Check email exists
        if (userRepository.existsByEmail(user.getEmail())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new ResponseStructure(
                            "Email is already registered",
                            HttpStatus.CONFLICT.value(),
                            null
                    ));
        }

        // Save user

        Users saved = userRepository.save(user);

        // Final success response
        return ResponseEntity
                .status(HttpStatus.CREATED) // 201 is correct for create
                .body(new ResponseStructure(
                        "User created successfully",
                        HttpStatus.CREATED.value(),
                        UserToDtoMapper.userToDto(saved)
                ));
    }
    public ResponseEntity<ResponseStructure> findUserById(Long id) {
        Users user = userRepository.findById(id)
                .orElseThrow(() -> new UserIdNotFoundException(id));

        ResponseStructure responseStructure =
                new ResponseStructure("SUCCESS", 200, UserToDtoMapper.userToDto(user));

        return new ResponseEntity<>(responseStructure, HttpStatus.OK);
    }
    public ResponseEntity<ResponseStructure> getAllUsers() {

        List<Users> users = userRepository.findAll();

        if (users.isEmpty()) {
            throw new DatabaseIsEmpty("Database is Empty");
        }

        List<ResponseDto> dtos = users.stream()
                .map(UserToDtoMapper::userToDto)
                .toList();

        ResponseStructure structure = new ResponseStructure(
                "SUCCESS",
                HttpStatus.OK.value(),
                dtos
        );

        return ResponseEntity.ok(structure);
    }

    public ResponseEntity<ResponseStructure> deleteUser(Long id) {

        Users user = userRepository.findById(id)
                .orElseThrow(() -> new UserIdNotFoundException(id));

        userRepository.delete(user);

        ResponseDelete responseDelete =
                new ResponseDelete(user.getUserId(), "SUCCESS");

        ResponseStructure structure =
                new ResponseStructure("SUCCESS", HttpStatus.OK.value(), responseDelete);

        return ResponseEntity.ok(structure);
    }
    public ResponseEntity<ResponseStructure> aduser(String username) {

        List<Users> matchedUsers = userRepository.findAll().stream()
                .filter(u -> u.getUserName().equals(username))
                .toList();

        if (matchedUsers.isEmpty()) {
            ResponseStructure structure =
                    new ResponseStructure("USER_NOT_FOUND", HttpStatus.NOT_FOUND.value(), null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(structure);
        }

        ResponseStructure structure =
                new ResponseStructure("SUCCESS", HttpStatus.OK.value(), matchedUsers);

        return ResponseEntity.ok(structure);
    }

}
