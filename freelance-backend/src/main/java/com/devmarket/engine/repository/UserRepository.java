package com.devmarket.engine.repository;

import com.devmarket.engine.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Email vachi user-ah kandupudikka
    Optional<User> findByEmail(String email);
}