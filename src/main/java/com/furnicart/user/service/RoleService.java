package com.furnicart.user.service;

import com.furnicart.user.Role;


public interface RoleService {
	
	 Role createRole(Role role);

	 Role getRoleByName(String name);
}
