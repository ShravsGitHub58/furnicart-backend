package com.furnicart.service;

import com.furnicart.entity.Role;


public interface RoleService {
	
	 Role createRole(Role role);

	 Role getRoleByName(String name);
}
