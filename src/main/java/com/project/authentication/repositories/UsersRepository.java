package com.project.authentication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.authentication.entities.Users;

public interface UsersRepository extends JpaRepository<Users, Integer> {

	Users findByUsername(String username);

}
