package com.furnicart.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furnicart.entity.Role;
import com.furnicart.repository.RoleRepository;
import com.furnicart.service.RoleService;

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
