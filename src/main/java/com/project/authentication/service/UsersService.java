package com.project.authentication.service;


import com.project.authentication.entities.Users;

public interface UsersService {
	  void signUp(Users user);

	boolean usernameExist(String username);
	Users getUser(String username);
}
