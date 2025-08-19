package com.project.authentication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.authentication.entities.Users;
import com.project.authentication.repositories.UsersRepository;

@Service
public  class UsersServiceImplimentation implements UsersService {
	@Autowired
      UsersRepository repo;
	public void signUp(Users user) {
		// TODO Auto-generated method stub
		repo.save(user);
	}

	public boolean usernameExist(String username) {
		Users user = repo.findByUsername(username);
		if(user != null) 
			return true;
		else
		    return false;
	}

	
	public Users getUser(String username) {
		return repo.findByUsername(username);
	}
	
	
    
}
