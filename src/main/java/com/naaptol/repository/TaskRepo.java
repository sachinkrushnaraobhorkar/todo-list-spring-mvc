package com.naaptol.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.naaptol.entity.TaskEntity;

@Repository
public interface TaskRepo  extends JpaRepository<TaskEntity, Integer>{
	
	

}
