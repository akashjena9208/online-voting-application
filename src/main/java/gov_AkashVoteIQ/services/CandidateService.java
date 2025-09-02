package gov_AkashVoteIQ.services;

import gov_AkashVoteIQ.entities.Candidate;
import jakarta.validation.Valid;

import java.util.List;

public interface CandidateService {
    Candidate addCandidate(@Valid Candidate candidate);

    List<Candidate> getAllCandiates();

    Candidate getCandidateById(Long id);

    Candidate updaateCandiate(Long id, Candidate updatedCandidate);

    void deleteCandidate(Long id);
}
