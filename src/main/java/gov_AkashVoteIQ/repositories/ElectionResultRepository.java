package gov_AkashVoteIQ.repositories;

import gov_AkashVoteIQ.entities.ElectionResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ElectionResultRepository  extends JpaRepository<ElectionResult,Long> {

    // Finds an election result by its election name
    // Returns an Optional to handle the case when no result is found
    //this method required  After the election result is declared Someone (admin or user) can check the result by providing the election name (e.g., "Lok Sabha 2024")
    Optional<ElectionResult> findByElectionName(String electionName);
}
