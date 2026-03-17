package com.example.online_voting_system.Service;
import com.example.online_voting_system.DTO.CandidateRequestDTO;
import com.example.online_voting_system.DTO.CandidateResponseDTO;
import com.example.online_voting_system.Entity.Candidate;
import com.example.online_voting_system.Entity.Election;
import com.example.online_voting_system.Exception_handling.UserNotFoundException;
import com.example.online_voting_system.Repository.CandidateRepository;
import com.example.online_voting_system.Repository.ElectionRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class CandidateService {
    private final ElectionRepository electionRepository;
    private final CandidateRepository candidateRepository;
    public CandidateService(ElectionRepository electionRepository, CandidateRepository candidateRepository){
        this.electionRepository=electionRepository;
        this.candidateRepository = candidateRepository;
    }
    public String addCandidate(Long id, CandidateRequestDTO dto){
        Election e=electionRepository.findById(id).orElseThrow(()->new UserNotFoundException("Id not found by adding candidate"+id));
        Candidate can=new Candidate();
        can.setCandidateName(dto.getCandidateName());
        can.setVoteCount(0);
        can.setElection(e);
        candidateRepository.save(can);
        return "candidate added successfully";
    }
    public List<CandidateResponseDTO> getAll(){
         List<Candidate> candidate=candidateRepository.findAll();
         List<CandidateResponseDTO> res=new ArrayList<>();
         for(Candidate can:candidate){
             CandidateResponseDTO dto1=new CandidateResponseDTO();
             dto1.setId(can.getcandidateId());
             dto1.setCandidateName(can.getCandidateName());
             dto1.setVoteCount(can.getVoteCount());
             dto1.setElectionId(can.getElection().getId());
             res.add(dto1);
         }
         return res;
    }
    public String updateCandidate(Long id,CandidateResponseDTO dto){
        Candidate c=candidateRepository.findById(id).orElseThrow(()->new UserNotFoundException("Id not found to update name"+id));
        c.setCandidateName(dto.getCandidateName());
        candidateRepository.save(c);
        return "candidate name updated successfully";

    }
    public String deleteCandidate(Long id){
        Candidate c=candidateRepository.findById(id).orElseThrow(()->new UserNotFoundException("Id not found to delete candidate"+id));
        candidateRepository.deleteById(id);
        return "candidate name deleted successfully";
    }

}
