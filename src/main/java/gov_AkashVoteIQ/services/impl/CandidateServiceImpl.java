package gov_AkashVoteIQ.services.impl;

import gov_AkashVoteIQ.entities.Candidate;
import gov_AkashVoteIQ.entities.Vote;
import gov_AkashVoteIQ.exception.ResourceNotFoundException;
import gov_AkashVoteIQ.repositories.CandidateRepository;
import gov_AkashVoteIQ.services.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing candidates.
 * <p>
 * Key points:
 * - Handles all CRUD operations for Candidate entity.
 * - Ensures data consistency with Vote entity during candidate deletion.
 * - Throws ResourceNotFoundException if candidate not found by ID.
 */

@Service
public class CandidateServiceImpl implements CandidateService {
    //if any candidate  remove then  any  voter vote this  particular candidate  vote is not count  that time vote count is null
    private CandidateRepository candidateRepository;

    @Autowired
    public CandidateServiceImpl(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    /**
     * Adds a new candidate to the database.
     *
     * @param candidate the candidate entity to save
     * @return saved candidate with generated ID
     */

    public Candidate addCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    /**
     * Fetches all candidates from the database.
     *
     * @return list of candidates
     */

    public List<Candidate> getAllCandiates() {
        return candidateRepository.findAll();
    }

    /**
     * Retrieves a candidate by ID.
     * Throws exception if not found.
     *
     * @param id candidate ID
     * @return candidate entity
     */

    public Candidate getCandidateById(Long id) {
        Candidate candidate = candidateRepository.findById(id).orElse(null);
        if (candidate == null) {
            throw new ResourceNotFoundException("candate with id :- " + id + " not found");

        }
        return candidate;
    }

    /**
     * Updates candidate details (name and party only).
     * Only non-null fields from updateCandidate will be updated.
     *
     * @param id              ID of the candidate to update
     * @param updateCandidate candidate data with updated fields
     * @return updated candidate entity
     */

    public Candidate updaateCandiate(Long id, Candidate updateCandidate) {
        Candidate candidate = getCandidateById(id);
        if (updateCandidate.getName() != null) {
            candidate.setName(updateCandidate.getName());
        }
        if (updateCandidate.getParty() != null) {
            candidate.setParty(updateCandidate.getParty());
        }
        return candidateRepository.save(candidate);

    }

    /**
     * Deletes a candidate safely.
     * <p>
     * Business rule:
     * - If a candidate is deleted, any votes linked to that candidate
     * will have their candidate reference set to null
     * (vote count for that candidate becomes irrelevant).
     * - This avoids foreign key constraint issues and keeps historical votes.
     * <p>
     * Steps:
     * 1. Fetch candidate by ID.
     * 2. Break the relationship between candidate and votes
     * by setting each vote's candidate field to null.
     * 3. Clear candidate's vote list to avoid Hibernate cascading issues.
     * 4. Delete the candidate.
     *
     * @param id ID of candidate to delete
     */
//if  candidate  have not single vote easily dlt if  any one vote then candidate delete that time vote table candidate id will null
    public void deleteCandidate(Long id) {
        // Step 1: fetch candidate
        Candidate candidate = getCandidateById(id); //candidate fetch
        // Step 2: get all votes for candidate
        List<Vote> votes = candidate.getVoteList(); // inside candidate all list will come  bcz we break the  link
        for (Vote v : votes) {
            v.setCandidate(null);// unlink candidate from each vote
        }
        // Step 3: clear the list to avoid persistence issues
        candidate.getVoteList().clear(); //clear the list so hibernate not thinking  candidate reference is available  all are clear
        // Step 4: delete candidate record
        candidateRepository.delete(candidate);  //jpa see you delete those candidate inside list not vote available  all depended on vote will null
    }
}
