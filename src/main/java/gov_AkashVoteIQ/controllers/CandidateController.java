package gov_AkashVoteIQ.controllers;

import gov_AkashVoteIQ.entities.Candidate;
import gov_AkashVoteIQ.services.CandidateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController // Returns JSON/XML directly in the response body
//@RequestMapping("/api/candidate") // Base URL for all endpoints
//@CrossOrigin // Allows cross-origin requests (frontend on another port/domain)
@CrossOrigin(origins = {"http://127.0.0.1:5501", "http://localhost:5501", "http://127.0.0.1:5500"})
@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private CandidateService candidateService;

    // Constructor injection for better testability and immutability
    @Autowired
    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    /**
     * Create a new candidate
     * POST /api/candidate/add
     */
    @PostMapping("/add")
    public ResponseEntity<Candidate> addCandidate(@RequestBody @Valid Candidate candidate) {
        Candidate savedCandidate = candidateService.addCandidate(candidate);
        return new ResponseEntity<>(savedCandidate, HttpStatus.CREATED);
    }

    /**
     * Get all candidates
     * GET /api/candidate/all
     */
   // @GetMapping("/all")
    @GetMapping("")
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        List<Candidate> candidates = candidateService.getAllCandiates();
        return ResponseEntity.ok(candidates);
    }

    /**
     * Get candidate by ID
     * GET /api/candidate/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        Candidate candidate = candidateService.getCandidateById(id);
        return ResponseEntity.ok(candidate);
    }

    /**
     * Update candidate details (name or party)
     * PUT /api/candidate/update/{id}
     */
    @PutMapping("/update/{id}")
    public ResponseEntity<Candidate> updateCandidate(
            @PathVariable Long id,
            @RequestBody Candidate updatedCandidate) {
        Candidate candidate = candidateService.updaateCandiate(id, updatedCandidate);
        return ResponseEntity.ok(candidate);
    }

    /**
     * Delete candidate by ID
     * DELETE /api/candidate/delete/{id}
     * - If votes exist for this candidate, their candidate reference will be set to null
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.ok("Candidate with ID " + id + " deleted successfully.");
    }
}
