package com.aulajparepository.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aulajparepository.entities.User;
import com.aulajparepository.repositories.UserRepository;

@RestController
@RequestMapping(value ="/users")
public class UserController {
	@Autowired
	private UserRepository repository;
	
	@GetMapping
	public ResponseEntity<List<User>> findAll() {
	    List<User> result = repository.findAll();
	    return ResponseEntity.ok(result);
	}
	
	@GetMapping(value="/page")
	public ResponseEntity<Page<User>> findAll(Pageable pageable) {
	    Page<User> result = repository.findAll(pageable);
	    return ResponseEntity.ok(result);
	    
	    /*
	     * Posso utilizar linhas de parâmetros para manipulação das páginas
	     * Ex: http://localhost:8080/users/page?page=0 - paginação
	     * Ex: http://localhost:8080/users/page?page=1&size=12 - paginação com número de páginas
	     * Ex: http://localhost:8080/users/page?page=1&size=12&sort=name,desc - paginação por ordem alfabética e em ordem ascendente ou descendente
	     */
	    
	}
}


