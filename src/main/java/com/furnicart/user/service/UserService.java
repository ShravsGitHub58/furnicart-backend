package com.furnicart.user.service;

import com.furnicart.user.User;
import com.furnicart.user.dto.AdminRegisterRequest;
import com.furnicart.user.dto.UserRegisterRequest;

public interface UserService {
	
	User createUser(UserRegisterRequest request);


	    User getUserByEmail(String email);
	    
	    User createAdmin(AdminRegisterRequest request);


}
