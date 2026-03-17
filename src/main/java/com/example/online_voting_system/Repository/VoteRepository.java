package com.example.online_voting_system.Repository;

import com.example.online_voting_system.Entity.Election;
import com.example.online_voting_system.Entity.User;
import com.example.online_voting_system.Entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote,Long> {
    Vote findByUserAndElection(User user,Election election);

}
