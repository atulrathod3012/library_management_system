package com.librarymanagementsystem.repository;


import com.librarymanagementsystem.entity.Users;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users,Long> {


    boolean existsByUserName(String userName);

    boolean existsByEmail(String email);
}
