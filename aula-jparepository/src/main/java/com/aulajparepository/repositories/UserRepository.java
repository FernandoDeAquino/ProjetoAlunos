package com.aulajparepository.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aulajparepository.entities.User;

public interface UserRepository extends JpaRepository<User,Long > {

}
