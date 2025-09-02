package gov_AkashVoteIQ.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "party is required")
    private  String party;
    private  int voteCount;

    // One candidate can have many votes
    @OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL)
    private List<Vote> voteList;   //whenever  voter not vote or cast that much time this is not show

}
