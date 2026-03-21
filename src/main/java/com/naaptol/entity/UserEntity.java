package com.naaptol.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class UserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userCredential;
	private String name;
	private String email;
	private Long phone;
	private String gender;
	private String password;
	
	@OneToMany(mappedBy = "userEntity" , cascade = CascadeType.ALL)
	public List<TaskEntity> tasks = new ArrayList<>();
	
	public Integer getUserCredential() {
		return userCredential;
	}
	public void setUserCredential(Integer userCredential) {
		this.userCredential = userCredential;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getPhone() {
		return phone;
	}
	public void setPhone(Long phone) {
		this.phone = phone;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	@Override
	public String toString() {
		return "UserEntity [userCredential=" + userCredential + ", name=" + name + ", email=" + email + ", phone="
				+ phone + ", gender=" + gender + ", password=" + password + "]";
	}	
	
	
	
}
