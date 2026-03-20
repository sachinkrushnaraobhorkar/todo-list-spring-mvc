package com.naaptol.service;

import java.security.spec.EncodedKeySpec;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.naaptol.beans.UserBean;
import com.naaptol.entity.UserEntity;
import com.naaptol.repository.UserRepo;

@Service
public class UserService {

	@Autowired
	UserRepo userRepo;
	
	public List<UserEntity> saveDataIntoDb(UserBean user) {
		
		UserEntity userEntity = new UserEntity();
		
		userEntity.setName(user.getName());
		userEntity.setEmail(user.getEmail());
		userEntity.setPhone(user.getPhone());
		userEntity.setGender(user.getGender());
		userEntity.setPassword(  user.getPassword());
		
		
		UserEntity save = userRepo.save(userEntity);
		
		List<UserEntity> all = userRepo.findAll();
		
		System.out.println("User Name In the Service Layer : "+ userEntity.getName());
		return all;
	}

	public String fetchDataIntoDb(UserBean user) {
		
		String byEmailid = userRepo.findByEmail(user.getEmail());
		// TODO Auto-generated method stub
		return byEmailid;
	}
	
}
