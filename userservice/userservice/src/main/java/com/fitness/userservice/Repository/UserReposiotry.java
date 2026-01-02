package com.fitness.userservice.Repository;

import Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserReposiotry extends JpaRepository<User, String> {
    boolean existsByEmail(String email);
}
