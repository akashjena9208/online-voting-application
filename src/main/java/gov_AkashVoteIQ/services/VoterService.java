package gov_AkashVoteIQ.services;

import gov_AkashVoteIQ.entities.Voter;
import jakarta.validation.Valid;

import java.util.List;


public interface VoterService {
    Voter registerVoter(Voter voter);


    List<Voter> getAllVoters();

    Voter getVoterById(Long id);

    Voter updateVoter(Long id, @Valid Voter voter);

    void deleteVoter(Long id);
}
