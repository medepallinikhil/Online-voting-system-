package com.example.online_voting_system.DTO;

public class CandidateResponseDTO {

    private String candidateName;
    private Integer voteCount;
    private Long id;
    private Long ElectionId;
    public CandidateResponseDTO(){

    }

    public String getCandidateName() {
        return candidateName;
    }

    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(Integer voteCount) {
        this.voteCount = voteCount;
    }

    public Long getElectionId() {
        return ElectionId;
    }

    public void setElectionId(Long electionId) {
        ElectionId = electionId;
    }
}
