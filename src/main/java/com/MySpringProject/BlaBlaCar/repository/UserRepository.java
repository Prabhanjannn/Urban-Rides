package com.MySpringProject.BlaBlaCar.repository;

import com.MySpringProject.BlaBlaCar.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);  // <--- ADD THIS

    Optional<User> findByName(String username); // optional, if needed
    List<User> findTop5ByOrderByIdDesc();

}
