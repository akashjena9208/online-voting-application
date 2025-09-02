package gov_AkashVoteIQ.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class VoteRequestDTO {
    @NotNull(message = "voter id required")
    Long voterId;
    @NotNull(message = "candidate id required")
    Long candidateId;

}
