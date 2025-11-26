package com.furnicart.service;

import com.furnicart.dto.AdminRegisterRequest;
import com.furnicart.dto.UserRegisterRequest;
import com.furnicart.entity.User;

public interface UserService {
	
	User createUser(UserRegisterRequest request);


	    User getUserByEmail(String email);
	    
	    User createAdmin(AdminRegisterRequest request);


}
