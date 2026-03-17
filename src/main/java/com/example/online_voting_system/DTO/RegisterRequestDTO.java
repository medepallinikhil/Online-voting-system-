package com.example.online_voting_system.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequestDTO {
    private Long id;
    @NotBlank(message="name should not be null")
    private String name;
    @Email(message="email should not be duplicate")
    private String email;
    @Size(min=6,max=20,message="password should be greater than 6 characters")
    private String password;
    @NotBlank(message="role should not be empty")
    private String role;
    public RegisterRequestDTO(){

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
    public void setPassword(String password){
        this.password=password;
    }
    public String getPassword(){
        return password;
    }
    public void setRole(String role){
        this.role=role;
    }
    public String getRole(){
        return role;
    }



}
