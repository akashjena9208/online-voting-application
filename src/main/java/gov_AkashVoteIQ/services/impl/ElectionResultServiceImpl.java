package gov_AkashVoteIQ.services.impl;

import gov_AkashVoteIQ.entities.Candidate;
import gov_AkashVoteIQ.entities.ElectionResult;
import gov_AkashVoteIQ.exception.ResourceNotFoundException;
import gov_AkashVoteIQ.repositories.CandidateRepository;
import gov_AkashVoteIQ.repositories.ElectionResultRepository;
import gov_AkashVoteIQ.repositories.VoteRepository;
import gov_AkashVoteIQ.services.ElectionResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ElectionResultServiceImpl implements ElectionResultService {

    private CandidateRepository candidateRepository;
    private ElectionResultRepository electionResultRepository;
    private VoteRepository voteRepository;

    @Autowired
    public ElectionResultServiceImpl(CandidateRepository candidateRepository, ElectionResultRepository electionResultRepository, VoteRepository voteRepository) {
        this.candidateRepository = candidateRepository;
        this.electionResultRepository = electionResultRepository;
        this.voteRepository = voteRepository;
    }




    public ElectionResult decleareElectionResult(String electionName) {
        //those election name  come in db already db present or not means election conduct only 2nd time check the result
        Optional<ElectionResult> exitingElectionResult = this.electionResultRepository.findByElectionName(electionName);
        if (exitingElectionResult.isPresent()) {
            return exitingElectionResult.get(); //entity object return
        }
        //result declare

        //1st check vote conduct or not
        if (voteRepository.count() == 0) {
            throw new IllegalStateException("Can not declre the reuslt as note votes has  been casted");
        }

        List<Candidate> allcandidates = candidateRepository.findAllByOrderByVoteCountDesc();
        if (allcandidates.isEmpty()) {
            throw new ResourceNotFoundException("No Candiadte Avilabel");

        }

        Candidate winner = allcandidates.get(0);
        //total vote cast
        int totalvotes = 0;
        for (Candidate candidate : allcandidates) {
            totalvotes += candidate.getVoteCount();

        }

        ElectionResult result = new ElectionResult();
        result.setElectionName(electionName);
        result.setWinner(winner);
        result.setTotalVoats(totalvotes);
        return electionResultRepository.save(result);

    }

    public  List<ElectionResult> getAllResult()
    {
        return  electionResultRepository.findAll();
    }


}
