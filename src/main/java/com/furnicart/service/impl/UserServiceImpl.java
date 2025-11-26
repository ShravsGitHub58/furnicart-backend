package com.furnicart.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.furnicart.dto.AdminRegisterRequest;
import com.furnicart.dto.UserRegisterRequest;
import com.furnicart.entity.Role;
import com.furnicart.entity.User;
import com.furnicart.exception.EmailAlreadyExistsException;
import com.furnicart.repository.UserRepository;
import com.furnicart.service.RoleService;
import com.furnicart.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleService roleService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User createUser(UserRegisterRequest request) {
    	
    	if (!request.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
    	    throw new IllegalArgumentException("Invalid email format");
    	}
    	
    	// 1. Duplicate email check
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());

        // Encrypt password
        String encryptedPassword = passwordEncoder.encode(request.getPassword());
        user.setPassword(encryptedPassword);

        // Assign default role
        Role customerRole = roleService.getRoleByName("CUSTOMER");
        user.getRoles().add(customerRole);

        return userRepository.save(user);
    }


    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }


	@Override
	public User createAdmin(AdminRegisterRequest request) {
		if (userRepository.existsByEmail(request.getEmail())) {
	        throw new EmailAlreadyExistsException("Email already exists: " + request.getEmail());
	    }

	    User user = new User();
	    user.setFullName(request.getFullName());
	    user.setEmail(request.getEmail());

	    // Encrypt password
	    user.setPassword(passwordEncoder.encode(request.getPassword()));

	    // Fetch ADMIN role
	    Role adminRole = roleService.getRoleByName("ADMIN");
	    user.getRoles().add(adminRole);

	    return userRepository.save(user);
	}
}
