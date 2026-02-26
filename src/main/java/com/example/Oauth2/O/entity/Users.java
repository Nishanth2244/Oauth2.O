package com.example.Oauth2.O.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Users {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String email;
	private String provider; // google / github
	private String providerId; // Google unique id

	private String profilePicture; // Google picture URL

	@Enumerated(EnumType.STRING) 
    private Roles role;
	
    private LocalDateTime createdAt;


}
