package gov_AkashVoteIQ.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Entity  // Marks this class as a JPA entity, mapping it to a table named "vote"
@Data
public class Vote {

    @Id  // Marks the primary key of this entity
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Auto-generates unique ID values for each vote record
    private Long id;

    /**
     * Relationship: One voter can cast exactly one vote.
     * - @OneToOne → A single Vote is linked to one Voter.
     * - @JoinColumn(name = "voter_id") → Adds a foreign key column in the vote table.
     * - unique = true → Ensures one voter cannot vote more than once.
     * - @JsonIgnore → Prevents infinite recursion when serializing to JSON.
     */

    // Each vote is cast by exactly one voter
    @OneToOne
    // Defines a one-to-one relationship between Vote and Voter 	Each vote is cast by one voter (and a voter can vote only once)
    @JoinColumn(name = "voter_id", unique = true)
    // Creates a foreign key column 'voter_id' in the vote table
    // `unique = true` ensures a voter can vote only once
    @JsonIgnore
    private Voter voter;


    /**
     * Relationship: Many votes can be cast for a single candidate.
     * - @ManyToOne → Multiple Vote records can point to the same Candidate.
     * - @JoinColumn(name = "candidate_id") → Adds a foreign key column in the vote table.
     * - @JsonIgnore → Avoids circular references in JSON output.
     */

    // Each vote is for one candidate, but a candidate can receive many votes
    @ManyToOne
    // Defines a many-to-one relationship: many votes → one candidate  Many votes can be cast for a single candidate


    @JoinColumn(name = "candidate_id")
    // Creates a foreign key column 'candidate_id' in the vote table
    @JsonIgnore
    private Candidate candidate;

    /**
     * Returns the ID of the voter who cast this vote.
     * - @JsonProperty("voter id") → Changes JSON key name to 'voter id'.
     */
    @JsonProperty("voter_id")
    public Long getVoterId() {
        return voter != null ? voter.getId() : null;
    }

    /**
     * Returns the ID of the candidate this vote was cast for.
     * - @JsonProperty("candidate id") → Changes JSON key name to 'candidate id'.
     */
    @JsonProperty("candidate_id")
    public Long getCandidateId() {
        return candidate != null ? candidate.getId() : null;
    }



}
