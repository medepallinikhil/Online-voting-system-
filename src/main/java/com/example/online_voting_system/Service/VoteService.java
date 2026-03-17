package com.example.online_voting_system.Service;

import com.example.online_voting_system.DTO.VoteRequestDTO;
import com.example.online_voting_system.Entity.Candidate;
import com.example.online_voting_system.Entity.Election;
import com.example.online_voting_system.Entity.User;
import com.example.online_voting_system.Entity.Vote;
import com.example.online_voting_system.Exception_handling.UserNotFoundException;
import com.example.online_voting_system.Repository.CandidateRepository;
import com.example.online_voting_system.Repository.ElectionRepository;
import com.example.online_voting_system.Repository.UserRepository;
import com.example.online_voting_system.Repository.VoteRepository;
import org.springframework.stereotype.Service;

@Service
public class VoteService {

    private final VoteRepository voteRepository;
    private final UserRepository userRepository;
    private final CandidateRepository candidateRepository;
    private final ElectionRepository electionRepository;

    public VoteService(VoteRepository voteRepository,
                       UserRepository userRepository,
                       CandidateRepository candidateRepository,
                       ElectionRepository electionRepository) {
        this.voteRepository = voteRepository;
        this.userRepository = userRepository;
        this.candidateRepository = candidateRepository;
        this.electionRepository = electionRepository;
    }

    public String castVote(VoteRequestDTO dto, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found to cast VOTE"));

        Candidate candidate = candidateRepository.findById(dto.getCandidateId())
                .orElseThrow(() -> new UserNotFoundException("Candidate not found to cast VOTE"));


        Election election = electionRepository.findById(dto.getElectionId())
                .orElseThrow(() -> new UserNotFoundException("Election not found to cast VOTE"));

        if (!election.getStatus().equals("ACTIVE")) {
            return "Election is not active";
        }
        Vote existingVote = voteRepository.findByUserAndElection(user, election);
        if (existingVote != null) {
            return "User already voted in this election";
        }

        Vote vote = new Vote();
        vote.setUser(user);
        vote.setCandidate(candidate);
        vote.setElection(election);

        voteRepository.save(vote);
        if (candidate.getVoteCount() == null) {
            candidate.setVoteCount(0);
        }

        candidate.setVoteCount(candidate.getVoteCount() + 1);
        candidateRepository.save(candidate);

        return "Vote cast successfully";
    }
}