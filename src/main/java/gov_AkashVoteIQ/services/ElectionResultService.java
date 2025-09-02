package gov_AkashVoteIQ.services;

import gov_AkashVoteIQ.entities.ElectionResult;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public interface ElectionResultService {
    ElectionResult decleareElectionResult(@NotBlank(message = "Election Name  required") String electionName);

    List<ElectionResult> getAllResult();
}
