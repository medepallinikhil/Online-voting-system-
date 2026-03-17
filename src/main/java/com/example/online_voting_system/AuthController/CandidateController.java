package com.example.online_voting_system.AuthController;

import com.example.online_voting_system.DTO.CandidateRequestDTO;
import com.example.online_voting_system.DTO.CandidateResponseDTO;
import com.example.online_voting_system.Service.CandidateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidate")
public class CandidateController {
    public final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }
    @PostMapping("/{id}/add")
    public String addCandidate(@PathVariable Long id,@RequestBody CandidateRequestDTO dto){
        return candidateService.addCandidate(id,dto);
    }
    @GetMapping("/all")
    public List<CandidateResponseDTO> getAll(){
        return candidateService.getAll();
    }
    @PutMapping("/update/{id}")
    public String updateCandidate(@PathVariable Long id,@RequestBody CandidateResponseDTO dto){
        return candidateService.updateCandidate(id,dto);
    }
    @DeleteMapping("/{id}/delete")
    public String deleteCandidate(@PathVariable Long id){
        return candidateService.deleteCandidate(id);
    }

}
