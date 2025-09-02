package gov_AkashVoteIQ.repositories;

import gov_AkashVoteIQ.entities.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote,Long> {
}
