package com.rest.web.services.restful_services.user;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;



@RestController
public class UserResources {

    private UserServiceDAO service;
    private Users savedUSer;

    public UserResources(UserServiceDAO service){
        this.service = service;
    }

    @GetMapping("/users")
    public List<Users> retrieveAllUsers(){
        return service.findAll();
    }
    
    @GetMapping("/users/{id}")
    public Users retrieveUser(@PathVariable int id){
        Users user = service.findOne(id);

        if(user == null)
            throw new UserNotFoundException("id: "+id);

        return user;
    }

    @DeleteMapping("/users/{id}")
    public void deleteById(@PathVariable int id){
        service.deleteUser(id);
    }

    @PostMapping("/users")
    public ResponseEntity<Users> createUser(@Valid @RequestBody Users user){
        Users savedUSer = service.save(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUSer.getId()).toUri();
        return ResponseEntity.created(location).build();
    }
    

}
