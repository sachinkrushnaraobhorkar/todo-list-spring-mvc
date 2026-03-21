package com.naaptol.beans;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;

public class TaskBean {

		
	private Integer taskPkId;
	private String taskName;
	private LocalDate taskDate;
	private LocalTime taskTime;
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
	
	
	
}
