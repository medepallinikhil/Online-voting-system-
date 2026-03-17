package com.example.online_voting_system.Repository;

import com.example.online_voting_system.Entity.User;
import com.example.online_voting_system.Entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {


    Optional<User> findByEmail(String email);
}
