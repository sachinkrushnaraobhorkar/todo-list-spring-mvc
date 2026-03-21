package com.naaptol.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.naaptol.entity.TaskEntity;
import com.naaptol.repository.TaskRepo;

@Service
public class TaskService {

	@Autowired
	TaskRepo taskRepo;
	
	public String saveTask(TaskEntity task) {
		
		
		TaskEntity save = taskRepo.save(task);
		
		System.out.println(save.getTaskPkId());
		
		return save.getTaskPkId() !=null && save.getTaskPkId() >0 ? "Ok" : "Sorry Have Problem Not able to save!";
	}
	
}
