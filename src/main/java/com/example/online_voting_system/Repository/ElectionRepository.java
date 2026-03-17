package com.example.online_voting_system.Repository;

import com.example.online_voting_system.Entity.Election;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ElectionRepository extends JpaRepository<Election, Long> {

}
