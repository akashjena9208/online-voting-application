package gov_AkashVoteIQ.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ElectionRequestDTO {

    @NotBlank(message = "Election Name  required")
    private String electionName;
}
