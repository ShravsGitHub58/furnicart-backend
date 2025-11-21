package com.furnicart.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furnicart.user.Role;
import com.furnicart.user.repository.RoleRepository;

@Service
public class RoleServiceImpl  implements RoleService{
	
	@Autowired
	private RoleRepository roleRepository;

	@Override
	public Role createRole(Role role) {
	    return roleRepository.save(role);
	}

	@Override
	public Role getRoleByName(String name) {
	    return roleRepository.findByName(name);
	}


}
