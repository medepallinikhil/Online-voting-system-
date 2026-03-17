package com.example.online_voting_system.DTO;


public class VoteRequestDTO {
    private Long userId;
    private Long candidateId;
    private Long electionId;


    public VoteRequestDTO(){

    }

    public Long getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(Long candidateId) {
        this.candidateId = candidateId;
    }

    public Long getElectionId() {
        return electionId;
    }

    public void setElectionId(Long electionId) {
        this.electionId = electionId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }


}
