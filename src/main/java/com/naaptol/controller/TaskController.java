package com.naaptol.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.naaptol.entity.TaskEntity;
import com.naaptol.service.TaskService;

@Controller
public class TaskController {

	@Autowired
	TaskService taskService;
	
	@GetMapping("/createNewTask")
	public String createNewTask(Model model) {
		
		System.out.println("In side the open task page <------");
		
		return "createTask";
		
	}
	
	@PostMapping("/saveTaskData")
	public String saveTaskData(Model model , TaskEntity taskEntity) {
		
		
		
		String saveTask = taskService.saveTask(taskEntity);  // entity binding is happen internally | in case of servlat we need to bind data 
		
		if( "Ok".equals(saveTask)) {
			model.addAttribute("status","Success");
		}else {
			model.addAttribute("status", "Failed");
		}
		
		return "home";
	}
	
	
}
