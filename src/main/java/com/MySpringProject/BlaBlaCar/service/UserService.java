package com.MySpringProject.BlaBlaCar.service;

import com.MySpringProject.BlaBlaCar.dto.UserRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.UserResponseDTO;
import com.MySpringProject.BlaBlaCar.entity.User;
import com.MySpringProject.BlaBlaCar.exception.ResourceNotFoundException;
import com.MySpringProject.BlaBlaCar.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ GET ALL
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ✅ GET BY ID
    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id " + id)
                );
        return mapToResponse(user);
    }

    // ✅ CREATE
    public UserResponseDTO createUser(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword()); // ⚠️ encode if needed
        user.setRole(dto.getRole());

        return mapToResponse(userRepository.save(user));
    }

    // ✅ UPDATE (FIXED)
    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id " + id)
                );

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());

        userRepository.save(user);

        return mapToResponse(user);
    }

    // ✅ DELETE
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id " + id);
        }
        userRepository.deleteById(id);
    }

    // ✅ DELETE ALL
    public void deleteAllUsers() {
        userRepository.deleteAll();
    }

    // ✅ DTO MAPPER
    private UserResponseDTO mapToResponse(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }
}
