package com.skillsphere.skillsphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillsphere.skillsphere.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

   User findByEmail(String email);
}