package gov_AkashVoteIQ.services.impl;

import gov_AkashVoteIQ.entities.Candidate;
import gov_AkashVoteIQ.entities.Vote;
import gov_AkashVoteIQ.entities.Voter;
import gov_AkashVoteIQ.exception.DuplicateResourceException;
import gov_AkashVoteIQ.exception.ResourceNotFoundException;
import gov_AkashVoteIQ.repositories.CandidateRepository;
import gov_AkashVoteIQ.repositories.VoterRepository;
import gov_AkashVoteIQ.services.VoterService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoterServiceImpl implements VoterService {

    // Repository to perform CRUD operations on Voter entity
    private VoterRepository voterRepository;

    // Repository for Candidate entity (not used here directly but injected, may be useful for future logic)
    //after voting candidate   will not need  be for delete, but we're learning purposed dlt if in amazon order purchaser  then cancel
    private CandidateRepository candidateRepository;

    // Constructor-based dependency injection of repositories
    @Autowired
    public VoterServiceImpl(VoterRepository voterRepository, CandidateRepository candidateRepository) {
        this.voterRepository = voterRepository;
        this.candidateRepository = candidateRepository;
    }

    /**
     * Registers a new voter.
     * If a voter with the same email already exists, throws DuplicateResourceException.
     *
     * @param voter Voter object to be saved
     * @return the saved Voter entity
     */
    public Voter registerVoter(Voter voter) {
        // Check for duplicate email
        if (voterRepository.existsByEmail(voter.getEmail())) {
            throw new DuplicateResourceException("Voter with email id: " + voter.getEmail() + " already exists");
        }
        // Save the new voter
        return voterRepository.save(voter);
    }

    /**
     * Fetches all registered voters from the database.
     *
     * @return List of Voter entities
     */
    public List<Voter> getAllVoters() {
        return voterRepository.findAll();
    }

    /**
     * Fetches a voter by their unique ID.
     * If not found, throws ResourceNotFoundException.
     *
     * @param id Voter ID
     * @return the Voter entity
     */
    public Voter getVoterById(Long id) {
        // Attempt to find the voter by ID
        Voter voter = voterRepository.findById(id).orElse(null);
        // Throw exception if not found
        if (voter == null) {
            throw new ResourceNotFoundException("Voter id: " + id + " is not present");
        }
        return voter;
    }


    /**
     * Updates an existing voter's details (name and email).
     * If the voter ID doesn't exist, throws ResourceNotFoundException.
     *
     * @param id          ID of the voter to be updated
     * @param updateVoter New data to be updated (name and email)
     * @return Updated Voter entity
     */
    public Voter updateVoter(Long id, Voter updateVoter) {
        // Try to fetch existing voter from the DB
        Voter voter = voterRepository.findById(id).orElse(null);

        // If voter not found, throw exception
        if (voter == null) {
            throw new ResourceNotFoundException("Voter id: " + id + " not found");
        }

        // Update name and email fields
        voter.setName(updateVoter.getName());
        voter.setEmail(updateVoter.getEmail());

        // Save the updated voter entity back to DB
        return voterRepository.save(voter);
    }

    /**
     * Deletes a voter by ID.
     * If the voter has already cast a vote, this method will reduce the candidate's vote count by 1.
     * If the voter ID doesn't exist, throws ResourceNotFoundException.
     *
     * @param id ID of the voter to delete
     *           <p>
     *           Why @Transactional on deleteVoter()?
     *           You’re updating two related entities in the same method: Candidate and Voter.
     *           If one fails and the other succeeds, it can lead to data inconsistency.
     * @Transactional ensures that both DB operations (vote count update & voter delete) succeed together or roll back if any error occurs.
     */
    @Transactional
    public void deleteVoter(Long id) {
        // Try to find the voter in the database
        Voter voter = voterRepository.findById(id).orElse(null);

        // If not found, throw exception
        if (voter == null) {
            throw new ResourceNotFoundException("Cannot delete voter with ID: " + id + " as it does not exist");
        }

        // If the voter has voted, decrease vote count of the candidate
        Vote vote = voter.getVote();
        if (vote != null) {
            Candidate candidate = vote.getCandidate();
            candidate.setVoteCount(candidate.getVoteCount() - 1);
            candidateRepository.save(candidate); // Save updated candidate vote count
        }

        // Delete the voter from the database
        voterRepository.delete(voter);
    }


}



