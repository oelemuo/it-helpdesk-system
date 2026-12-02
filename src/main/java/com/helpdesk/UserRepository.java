package com.helpdesk;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer>{

    boolean existsByEmail(String email);
}
/*
* existsByEmail() checks whether an email address is already registered
* */