package com.MySpringProject.BlaBlaCar.controller;

import com.MySpringProject.BlaBlaCar.dto.UserRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.UserResponseDTO;
import com.MySpringProject.BlaBlaCar.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUser(@PathVariable("id") Long id) {
        return userService.getUserById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
    }
    
    @DeleteMapping("/delete-all")
    public void deleteAllUsers() {
        userService.deleteAllUsers();
    }


    @PostMapping
    public UserResponseDTO createUser(@RequestBody UserRequestDTO dto) {
        return userService.createUser(dto);
    }
    
    @PutMapping("/{id}")
    public UserResponseDTO updateUser(
            @PathVariable("id") Long id,
            @RequestBody UserRequestDTO dto
    ) {
        return userService.updateUser(id, dto);
    }

}
