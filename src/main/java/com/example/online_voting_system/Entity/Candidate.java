package com.example.online_voting_system.Entity;

import jakarta.persistence.*;


@Entity
public class Candidate {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long candidateId;
    private String candidateName;
    private Integer voteCount;
    @ManyToOne
    @JoinColumn(name="election_id")
    private Election election;
    public Candidate() {
    }
    public Candidate(Election election) {
        this.election = election;
    }
    public Integer getVoteCount() {
        return voteCount;
    }
    public void setVoteCount(Integer voteCount) {
        this.voteCount = voteCount;
    }
    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }
    public String getCandidateName() {
        return candidateName;
    }
    public Long getcandidateId() {
        return candidateId;
    }
    public void setId(Long candidateId) {
        this.candidateId = candidateId;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }


}
