package com.furnicart.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.furnicart.user.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
    
    boolean existsByEmail(String email);


}
