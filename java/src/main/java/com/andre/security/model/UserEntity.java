package com.andre.security.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// this class represents the user entity that will be stored in the database
@Entity
public class UserEntity {
    
    // utilize JPA annotations to define the entity and its primary key
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String username;
    private String password;
    private String roles; // comma-separated roles (e.g., "USER,ADMIN")



    // getters & setters
    public Long getId() {
        return id;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public String getRoles() {
        return roles;
    }

    public void setId(Long id) {
        this.id = id;
    } 
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setRoles(String roles) {
        this.roles = roles;
    }

}
