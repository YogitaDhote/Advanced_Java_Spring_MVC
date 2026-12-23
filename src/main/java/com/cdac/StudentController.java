package com.cdac;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class StudentController {
	ArrayList<Student> list = new ArrayList<>();
	
	@GetMapping("/login")
	public String showLogin() {
		return "login";
	}
	@PostMapping("/login")
	public String gotLogin(
			@RequestParam("username") String name,
			@RequestParam("password") String password,
			Model model
			) {
		if("Yogita".equals(name) && "a123".equals(password)) {
			model.addAttribute("name",name);
			return "register";
		}
		else {
			return "login";
		}
	}
	
	@GetMapping("/register")
	public String getRegister() {
		return "register";
	}
	@PostMapping("/register")
	public String register(
			@RequestParam("sid") int id,
			@RequestParam("name") String name,
			@RequestParam ("email") String email,
			@RequestParam ("course") String course,
			Model model
			) {
		Student s = new Student(id, name, email, course);
		list.add(s);
		model.addAttribute("message","Registered Successfully ");
		model.addAttribute("name",name);
		return "success";
	}
	
	@GetMapping("/success")
	public String showSuccess() {
		return "success";
	}
	
	@GetMapping("/view")
	public String showView(Model model) {
		model.addAttribute("students", list);
		return "view";
	}
	
}
