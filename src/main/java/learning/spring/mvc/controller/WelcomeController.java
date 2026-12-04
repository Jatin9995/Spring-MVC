package learning.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class WelcomeController {
	

	
	@RequestMapping("/welcome")
	public String greet() {
		
		System.out.println("Welcome method run");
		return "welcome";
	}
	
	@RequestMapping("/")
	public String hello() {
		System.out.println("Hello method run");
		return "index11";
	}
	
	@RequestMapping("/admin")
	public String adminLogin() {
		System.out.println("admin method run");
		return "redirect:/welcome";
	}
	
}


