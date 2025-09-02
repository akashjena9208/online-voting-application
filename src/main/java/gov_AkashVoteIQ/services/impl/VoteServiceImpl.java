package gov_AkashVoteIQ.services.impl;


import gov_AkashVoteIQ.entities.Candidate;
import gov_AkashVoteIQ.entities.Vote;
import gov_AkashVoteIQ.entities.Voter;
import gov_AkashVoteIQ.exception.ResourceNotFoundException;
import gov_AkashVoteIQ.exception.VoteNotAllowException;
import gov_AkashVoteIQ.repositories.CandidateRepository;
import gov_AkashVoteIQ.repositories.VoteRepository;
import gov_AkashVoteIQ.repositories.VoterRepository;
import gov_AkashVoteIQ.services.VoteService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteServiceImpl implements VoteService {

    private VoteRepository voteRepository;
    private CandidateRepository candidateRepository;
    private VoterRepository voterRepository;

    @Autowired
    public VoteServiceImpl(VoteRepository voteRepository, CandidateRepository candidateRepository, VoterRepository voterRepository) {
        this.voteRepository = voteRepository;
        this.candidateRepository = candidateRepository;
        this.voterRepository = voterRepository;
    }

    @Transactional
    public Vote castedVote(Long voterId, Long candidateId) {
        if (!voterRepository.existsById(voterId)) {
            throw new ResourceNotFoundException("Voter Not Found With Id " + voterId);
        }
        if (!candidateRepository.existsById(candidateId)) {
            throw new ResourceNotFoundException("Candidate Not Found With Id " + candidateId);
        }
        //when we  call hasvoted.hasvoted method of a voter so object obtain
        //fetch the voter
        Voter voter = voterRepository.findById(voterId).get();

        if (voter.isHasVoted()) {
            throw new VoteNotAllowException("Voter id : " + voterId + " has already cast vote");
        }

        //Candidate fetch bcz increment and decrement exactly increment
        Candidate candidate = candidateRepository.findById(candidateId).get();
        //Db Changes ,inside vote table record ADD
        Vote vote = new Vote();
        vote.setVoter(voter);
        vote.setCandidate(candidate);
        voteRepository.save(vote);

        //candidate counting creepiness
        candidate.setVoteCount(candidate.getVoteCount() + 1);

        candidateRepository.save(candidate);

        // Save updates (transactional flush)
        voter.setHasVoted(true);
        voterRepository.save(voter);

        return vote;
    }


    public List<Vote>  getAllVote()
    {
        return voteRepository.findAll();
    }
}
