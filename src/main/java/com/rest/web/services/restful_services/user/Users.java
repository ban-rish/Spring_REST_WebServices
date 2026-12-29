package com.rest.web.services.restful_services.user;

import java.time.LocalDate;

import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public class Users {

    private Integer id;
    @Size(min = 3, message = "Name should be at least 3 letters")
    private String name;
    @Past(message = "Birth Date should always be in the past")
    private LocalDate birthDate;
    
    public Users(Integer id, String name, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Users [id=" + id + ", name=" + name + ", birthDate=" + birthDate + "]";
    }

    

}
