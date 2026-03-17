package com.example.online_voting_system.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegisterResponseDTO {

    @NotBlank(message="name should not be null")
    private String name;
    @Email(message="email should not be duplicate")
    private String email;

    private String role;
    public RegisterResponseDTO(){

    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getEmail(){
        return email;
    }

    public void setRole(String role){
        this.role=role;
    }
    public String getRole(){
        return role;
    }



}

