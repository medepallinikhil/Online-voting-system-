package com.example.online_voting_system.DTO;

public class CandidateRequestDTO {
    private String candidateName;
    private Long candidate_id;

    public String getCandidateName() {
        return candidateName;
    }

    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    public Long getCandidate_Id() {
        return candidate_id;
    }

    public void setCandidate_Id(Long candidate_id) {
        this.candidate_id = candidate_id;
    }
}
