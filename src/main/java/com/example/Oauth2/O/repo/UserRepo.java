package com.example.Oauth2.O.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Oauth2.O.entity.Users;


@Repository
public interface UserRepo extends JpaRepository<Users, Long> {

	Optional<Users> findByEmail(String email);

}
