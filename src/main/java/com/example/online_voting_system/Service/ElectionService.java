package com.example.online_voting_system.Service;

import com.example.online_voting_system.DTO.ElectionRequestDTO;
import com.example.online_voting_system.Entity.Election;
import com.example.online_voting_system.Exception_handling.UserNotFoundException;
import com.example.online_voting_system.Repository.ElectionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ElectionService {
    private final ElectionRepository electionRepository;

    public ElectionService(ElectionRepository electionRepository) {
        this.electionRepository = electionRepository;
    }

    public String createElection(ElectionRequestDTO dto){
         Election ele=new Election();
         ele.setTitle(dto.getTitle());
         ele.setStatus("CREATED");
         Election e=electionRepository.save(ele);
         return "Election created successfully";
    }
    public List<Election> getAllElections(){
        return electionRepository.findAll();
    }
    public String activeElection(Long id){
        Election e=electionRepository.findById(id).orElseThrow(()->new UserNotFoundException("Id not found to active"));
        e.setStatus("ACTIVE");
        electionRepository.save(e);
        return "Active election Successfully";
    }
    public String closeElection(Long id){
        Election e=electionRepository.findById(id).orElseThrow(()->new UserNotFoundException("Id not found to close"));
        e.setStatus("CLOSE");
        electionRepository.save(e);
        return "election closed successfully";

    }
    public String delete(Long id){
        electionRepository.deleteById(id);
        return "deleted successfully";

    }

}
