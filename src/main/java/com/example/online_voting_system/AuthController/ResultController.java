package com.example.online_voting_system.AuthController;

import com.example.online_voting_system.DTO.WinnerDTO;
import com.example.online_voting_system.Service.ResultService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/results")
public class ResultController {


    private ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    @GetMapping("/winner/{electionId}")
    public List<WinnerDTO> getWinner(@PathVariable Long electionId) {

        return resultService.getWinner(electionId);

    }
}
