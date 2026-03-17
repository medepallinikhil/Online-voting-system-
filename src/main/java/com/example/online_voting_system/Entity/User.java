    package com.example.online_voting_system.Entity;

    import jakarta.persistence.*;

    @Entity
    public class User {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String role;

        private String email;
        private String password;
        public User(){

        }
        public void setId(Long id){
            this.id=id;
        }
        public Long getId(){
            return id;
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
