package gov_AkashVoteIQ.controllers;

import gov_AkashVoteIQ.dto.ElectionRequestDTO;
import gov_AkashVoteIQ.dto.ElectionResponoseDTO;
import gov_AkashVoteIQ.entities.ElectionResult;
import gov_AkashVoteIQ.services.ElectionResultService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
//@RequestMapping("/api/election-result")
//@CrossOrigin

@CrossOrigin(origins = {"http://127.0.0.1:5501", "http://localhost:5501", "http://127.0.0.1:5500"})
@RestController
@RequestMapping("/api/election-result")
public class ElectionResultController {
    private ElectionResultService electionResultService;

    @Autowired
    public ElectionResultController(ElectionResultService electionResultService) {
        this.electionResultService = electionResultService;
    }


    @PostMapping("/declare")
    public ResponseEntity<ElectionResponoseDTO> decleareElectionResult(@RequestBody @Valid ElectionRequestDTO electionRequestDTO) {
        ElectionResult electionResult = electionResultService.decleareElectionResult(electionRequestDTO.getElectionName());
        ElectionResponoseDTO responoseDTO = new ElectionResponoseDTO();
        responoseDTO.setElectionName(electionResult.getElectionName());
        responoseDTO.setTotalVotes(electionResult.getTotalVoats());
        responoseDTO.setWinnerId(electionResult.getWinnerId());
        responoseDTO.setWinnerVotes(electionResult.getWinner().getVoteCount());
        return ResponseEntity.ok(responoseDTO);


    }


    @GetMapping("")
    public  ResponseEntity<List<ElectionResult>> getAllResult()
    {
        List<ElectionResult> results=electionResultService.getAllResult();
        return  ResponseEntity.ok(results);
    }


}
