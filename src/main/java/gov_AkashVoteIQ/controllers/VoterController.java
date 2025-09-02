package gov_AkashVoteIQ.controllers;

import gov_AkashVoteIQ.entities.Voter;
import gov_AkashVoteIQ.services.VoterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//
//@RestController
//@RequestMapping("/api/voters")
//@CrossOrigin(origins = {"http://127.0.0.1:5501", "http://localhost:5501"})
@CrossOrigin(origins = {"http://127.0.0.1:5501", "http://localhost:5501", "http://127.0.0.1:5500"})
@RestController
@RequestMapping("/api/voters")
public class VoterController {

    private VoterService voterService;

    @Autowired
    public VoterController(VoterService voterService) {
        this.voterService = voterService;
    }
    // 1. Register a new voter
    //@PostMapping("/register")
    @PostMapping("")
    public ResponseEntity<Voter> registerVoter(@RequestBody @Valid Voter voter) {
        Voter savedVoter = voterService.registerVoter(voter);
        return new ResponseEntity<>(savedVoter, HttpStatus.CREATED);
    }

    // 2. Get all voters
//    @GetMapping
    @GetMapping("")
    public ResponseEntity<List<Voter>> getAllVoters() {
        List<Voter> voters = voterService.getAllVoters();
        return new ResponseEntity<>(voters, HttpStatus.OK);
    }

    // 3. Get voter by ID
      @GetMapping("/{id}")
    public ResponseEntity<Voter> getVoterById(@PathVariable Long id) {
        Voter voter = voterService.getVoterById(id);
        return new ResponseEntity<>(voter, HttpStatus.OK);
    }

    // 4. Update voter by ID
    @PutMapping("/{id}")
    public ResponseEntity<Voter> updateVoter(@PathVariable Long id, @RequestBody @Valid Voter voter) {
        Voter updatedVoter = voterService.updateVoter(id, voter);
        return new ResponseEntity<>(updatedVoter, HttpStatus.OK);
    }

    // 5. Delete voter by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVoter(@PathVariable Long id) {
        voterService.deleteVoter(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
