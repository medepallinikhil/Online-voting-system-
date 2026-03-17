package com.example.online_voting_system.Repository;

import com.example.online_voting_system.Entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidateRepository extends JpaRepository<Candidate,Long> {
    List<Candidate> findByElectionId(Long electionId);
}
