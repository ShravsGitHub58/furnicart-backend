package com.furnicart.user.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.furnicart.security.JwtUtil;
import com.furnicart.user.Role;
import com.furnicart.user.User;
import com.furnicart.user.dto.AdminRegisterRequest;
import com.furnicart.user.dto.LoginRequest;
import com.furnicart.user.dto.UserRegisterRequest;
import com.furnicart.user.dto.UserResponse;
import com.furnicart.user.service.RoleService;
import com.furnicart.user.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {
	@Autowired
	 private UserService userService;
	
	 @Autowired
	    private RoleService roleService;
	 
	 @Autowired
	 private PasswordEncoder passwordEncoder;

	 @Autowired
	 private JwtUtil jwtUtil;
	 
	// Create role
	 @PostMapping("/roles")
	 public Role createRole(@RequestBody Role role) {
	     System.out.println("ROLE RECEIVED FROM POSTMAN = " + role.getName());
	     System.out.println("FULL OBJECT = " + role);
	     return roleService.createRole(role);
	 }
	    
	 @PostMapping("/users")
	 public UserResponse createUser(@RequestBody UserRegisterRequest request) {

	     User savedUser = userService.createUser(request);

//	   System.out.println( savedUser.getRoles()+"ghjf");
	     // Convert roles to role names
	     Set<String> roleNames = savedUser.getRoles()
	                                      .stream()
	                                      .map(Role::getName)
	                                      .collect(Collectors.toSet());

	     return new UserResponse(
	             savedUser.getId(),
	             savedUser.getFullName(),
	             savedUser.getEmail(),
	             roleNames
	     );
	 }
	 // Fetch user by email
	    @GetMapping("/users/{email}")
	    public User getUserByEmail(@PathVariable String email) {
	        return userService.getUserByEmail(email);
	    }
	    
	    @PostMapping("/login")
	    public Map<String, String> login(@RequestBody LoginRequest request) {

	        User user = userService.getUserByEmail(request.getEmail());

	        if (user == null) {
	            throw new RuntimeException("Invalid email or password");
	        }

	        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
	            throw new RuntimeException("Invalid email or password");
	        }

	        // Generate JWT
	        String token = jwtUtil.generateToken(user.getEmail());

	        System.out.print(token + "myToken");
	        
	        Map<String, String> response = new HashMap<>();
	        response.put("token", token);

	        return response;
	    }
	    
	    @GetMapping("/secure")
	    public String secureData() {
	        return "This is protected!";
	    }
	    
	    @PostMapping("/admin")
	    public UserResponse createAdmin(@RequestBody AdminRegisterRequest request) {

	        User admin = userService.createAdmin(request);

	        // Convert roles to a Set<String> of role names
	        Set<String> roleNames = admin.getRoles().stream()
	                .map(Role::getName)
	                .collect(Collectors.toSet());

	        return new UserResponse(
	                admin.getId(),
	                admin.getFullName(),
	                admin.getEmail(),
	                roleNames
	        );
	    }


	    

	
	

}
