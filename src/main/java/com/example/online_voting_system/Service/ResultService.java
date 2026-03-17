package com.example.online_voting_system.Service;


import com.example.online_voting_system.DTO.WinnerDTO;
import com.example.online_voting_system.Entity.Candidate;
import com.example.online_voting_system.Repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResultService {

    private CandidateRepository candidateRepository;

    public ResultService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }
    public List<WinnerDTO> getWinner(Long electionId) {
        List<Candidate> candidates = candidateRepository.findByElectionId(electionId);
        List<WinnerDTO> winners = new ArrayList<>();

        int maxVotes = 0;
        for (Candidate c : candidates) {
            if (c.getVoteCount() > maxVotes) {
                maxVotes = c.getVoteCount();
            }
        }

        for (Candidate c : candidates) {
            if (c.getVoteCount() == maxVotes) {
                winners.add(new WinnerDTO(c.getCandidateName(), c.getVoteCount()));
            }
        }

        return winners;
    }




}


