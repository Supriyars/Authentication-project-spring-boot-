package com.project.authentication.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import com.project.authentication.entities.UserLoginData;
import com.project.authentication.entities.Users;
import com.project.authentication.service.UsersService;

@Controller
public class UsersController {
	@Autowired
	UsersService service;
    @GetMapping("/open_signUp")
    public String open_signUp() {
    	return "sign_up";
    }
    @GetMapping("/open_signIn")
    public String open_signIn() {
    	return "sign_in";
    }
    @PostMapping("/signUp")
    public String signUp(@ModelAttribute Users user, Model m) {
    	String username = user.getUsername();
    	boolean usernameExist  = service.usernameExist(username);
        if(usernameExist == false) 
        	service.signUp(user);
        else {
        	m.addAttribute("msg","Username already exists!");
            return "sign_up";
        }
    	return "index";
    }
    @PostMapping("/signIn")
    public String signIn(@ModelAttribute UserLoginData data, Model m) {
        Users dbUser = service.getUser(data.getUsername());
        
        if(dbUser != null && data.getPassword().equals(dbUser.getPassword())) {
            return "redirect:/success"; // Use redirect to prevent form resubmission
        }
        
        m.addAttribute("errorMsg", "Wrong credentials, try again!");
        return "sign_in";
    }

    @GetMapping("/success")
    public String successPage() {
        return "success";
    }
}
