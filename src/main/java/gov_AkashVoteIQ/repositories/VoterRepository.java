package gov_AkashVoteIQ.repositories;

import gov_AkashVoteIQ.entities.Voter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoterRepository  extends JpaRepository<Voter,Long> {

    // Checks if a voter already exists with the given email
    boolean existsByEmail(String email);
   //We don't used  findByEmail(...)  bcz returns the full object, even when you only care whether it exists or not.This means more data fetched from the database, which slows things down unnecessarily.
}
