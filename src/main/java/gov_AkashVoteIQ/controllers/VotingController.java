package gov_AkashVoteIQ.controllers;

import gov_AkashVoteIQ.dto.VoteRequestDTO;
import gov_AkashVoteIQ.dto.VoteResponseDTO;
import gov_AkashVoteIQ.entities.Vote;
import gov_AkashVoteIQ.services.VoteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//
//@RestController
//@RequestMapping("/api/votes")
//@CrossOrigin(origins = {"http://127.0.0.1:5501", "http://localhost:5501"})
@CrossOrigin(origins = {"http://127.0.0.1:5501", "http://localhost:5501", "http://127.0.0.1:5500"})
@RestController
@RequestMapping("/api/votes")
public class VotingController {
    private VoteService voteService;

    @Autowired
    public VotingController(VoteService voteService) {
        this.voteService = voteService;
    }

    @PostMapping("/cast")
    public ResponseEntity<VoteResponseDTO> castedVote(@RequestBody @Valid VoteRequestDTO voteRequestDTO)
    {
        Vote vote =voteService.castedVote(voteRequestDTO.getVoterId(),voteRequestDTO.getCandidateId());
        VoteResponseDTO voteResponseDTO=new VoteResponseDTO("Voted Cast SucessFully",true,vote.getVoterId(), vote.getCandidateId());
        return new ResponseEntity<>(voteResponseDTO, HttpStatus.CREATED);
    }

//    @GetMapping
@GetMapping("")
    public  ResponseEntity<List<Vote>>  getAllVote()
    {
        List<Vote> votes=voteService.getAllVote();
        return  new ResponseEntity<>(votes,HttpStatus.OK);
    }


}
