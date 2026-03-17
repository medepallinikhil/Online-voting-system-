package com.example.online_voting_system.AuthController;

import com.example.online_voting_system.DTO.ElectionRequestDTO;
import com.example.online_voting_system.Entity.Election;
import com.example.online_voting_system.Service.ElectionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/election")
public class ElectionController {

    private final ElectionService electionService;

    public ElectionController(ElectionService electionService) {
        this.electionService = electionService;
    }

    @PostMapping("/create")
    public String createElection(@RequestBody ElectionRequestDTO dto){
        return electionService.createElection(dto);
    }
    @GetMapping("/all")
    public List<Election> getAll() {
        return electionService.getAllElections();
    }
    @PutMapping("/find/{id}/active")
    public String activeElection(@PathVariable Long id) {
        return electionService.activeElection(id);
    }
    @PutMapping("/find/{id}/close")
    public String closeElection(@PathVariable Long id){
        return electionService.closeElection(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteElection(@PathVariable Long id){

        return electionService.delete(id);
    }
}

