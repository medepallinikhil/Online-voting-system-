package com.example.online_voting_system.DTO;

public class WinnerDTO {
    private String name;
    private int votes;

    public WinnerDTO(String name, int votes) {
        this.name = name;
        this.votes = votes;
    }
    public String getName() {
        return name;
    }

    public int getVotes() {
        return votes;
    }
}
