package gov_AkashVoteIQ.services;

import gov_AkashVoteIQ.entities.Vote;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public interface VoteService {
    Vote castedVote(@NotNull(message = "voter id required") Long voterId, @NotNull(message = "candidate id required") Long candidateId);


    List<Vote> getAllVote();
}
