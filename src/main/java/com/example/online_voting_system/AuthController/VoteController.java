package com.example.online_voting_system.AuthController;

import com.example.online_voting_system.DTO.VoteRequestDTO;
import com.example.online_voting_system.Service.VoteService;
import com.example.online_voting_system.util.JWtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vote")
public class VoteController {

    private final VoteService voteService;
    private JWtUtil jwtUtil;
    public VoteController(VoteService voteService, JWtUtil jwtUtil) {
        this.voteService = voteService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/cast")
    public String castVote(@RequestBody VoteRequestDTO dto, HttpServletRequest request) {
        String header=request.getHeader("Authorization");
        String token=header.substring(7);
        String email=jwtUtil.extractEmail(token);
        return voteService.castVote(dto,email);
    }
}
