package com.cdac.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cdac.entity.User;
import com.cdac.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
	@Autowired
	UserService service;
	
	@GetMapping("/")
	public String loginPage() {
		return "login";
	}
	
	@GetMapping("/register")
	public String registerPage(Model model) {
		model.addAttribute("user", new User());
		
		return "register";
		
	}
	
	@PostMapping("/saveUser")
	public String saveUser(@ModelAttribute User user) {
		service.register(user);
		
		return "redirect:/";
	}
	
	@GetMapping("/dashboard")
	public String dashboard() {

	    return "dashboard";
	}
	
	@PostMapping("/login")
	public String login(@RequestParam String email, @RequestParam String password, HttpSession session) {
		User user = service.login(email, password);
		
		if(user != null) {
			session.setAttribute("username", user.getName());
			return "redirect:/dashboard";
		}
		
		return "login";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
}
