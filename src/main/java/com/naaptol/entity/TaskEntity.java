package com.naaptol.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "To_Do_Task")
public class TaskEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer taskPkId;
	
	@Column(name="task_name",nullable = false ,length = 255)
	private String taskName;
	private LocalDate taskDate;
	private LocalTime taskTime;
	
	@Column(name = "created_date")
	private LocalDateTime createdDate;
	 
	@ManyToOne
	@JoinColumn(name =  "fkUserId")
	public UserEntity userEntity ; 

	public Integer getTaskPkId() {
		return taskPkId;
	}

	public void setTaskPkId(Integer taskPkId) {
		this.taskPkId = taskPkId;
	}

	public String getTaskName() {
		return taskName;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	public LocalDate getTaskDate() {
		return taskDate;
	}

	public void setTaskDate(LocalDate taskDate) {
		this.taskDate = taskDate;
	}

	public LocalTime getTaskTime() {
		return taskTime;
	}

	public void setTaskTime(LocalTime taskTime) {
		this.taskTime = taskTime;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	@Override
	public String toString() {
		return "TaskEntity [taskPkId=" + taskPkId + ", taskName=" + taskName + ", taskDate=" + taskDate + ", taskTime="
				+ taskTime + ", createdDate=" + createdDate + "]";
	} 
	
	
	
	
}
