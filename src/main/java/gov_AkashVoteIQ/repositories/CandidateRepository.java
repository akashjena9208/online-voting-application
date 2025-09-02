package gov_AkashVoteIQ.repositories;

import gov_AkashVoteIQ.entities.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidateRepository  extends JpaRepository<Candidate,Long> {

    // Retrieves all candidates from the database
    // and sorts them in descending order based on voteCount
    // Useful for displaying top candidates (e.g., leaderboard or winner list)
    List<Candidate> findAllByOrderByVoteCountDesc();
}
