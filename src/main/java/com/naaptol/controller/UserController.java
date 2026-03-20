package com.naaptol.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.naaptol.beans.UserBean;
import com.naaptol.entity.UserEntity;
import com.naaptol.service.UserService;

@Controller
public class UserController {

	@Autowired
	UserService userService;
	
	
	  @GetMapping("/sign_in")
	  public String signInPage() {
	        return "sign_in"; // must match file name
	    }
	  
	  
	
	@PostMapping("/registerSign_in") // after submit sign_in page we will redirect the data into database.
	public String signInPage(UserBean user ,Model model) {
		
		System.out.println(user.toString());
		
		
		
		// Status : Failed or Success ! 
		
		return "login";
	}
	
	@GetMapping("/openHome")
	public String homePage(Model model, UserBean user) {
		
		String  fetchUserNmae = userService.fetchDataIntoDb(user);
		 System.out.println(fetchUserNmae+" dose it working ");
		model.addAttribute("userName", fetchUserNmae);
		
		
		return "home";
	}
	
	
}
