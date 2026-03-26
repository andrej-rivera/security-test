package com.andre.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.andre.security.model.UserEntity;

// can extend either JpaRepository or CrudRepository, both will work
// JPA comes with extra features and CrudRepository is more basic)
@Repository
public interface UserRepository  extends JpaRepository<UserEntity, Long>{
    Optional<UserEntity> findByUsername(String username);
}