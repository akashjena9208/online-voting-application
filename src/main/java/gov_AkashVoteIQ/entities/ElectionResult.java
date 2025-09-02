package gov_AkashVoteIQ.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class ElectionResult {
    @Id  // Marks the primary key of this entity
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Auto-generates unique ID values for each vote record
    private Long id;

    @NotBlank(message = "Election name is required")
    private String electionName;  // Name of the election (e.g., "2025 General Election")

    private int totalVoats;  // Total number of votes cast (note: typo in 'Voats' – should be 'Votes')

    // One winner per result, refers to a Candidate
    @OneToOne  // Each election result has exactly one winning candidate
    @JoinColumn(name = "winner_id")  // Creates a foreign key column in the ElectionResult table
    @JsonIgnore
    private Candidate winner;

    @JsonProperty("winnerId")
    public Long getWinnerId()
    {
        return  winner!=null?winner.getId():null;
    }


}
