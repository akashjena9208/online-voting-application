package gov_AkashVoteIQ.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

//Jpa using non parametrize constructor create object and initialize  using setter  so don't need ars or all args
@Data
@Entity
public class Voter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name is required")
    private String name;
    @Email(message = "Enter a valid email")
    private String email;
    private boolean hasVoted = false;
    // Mapping voter(parent in db) vote(child in  db),(in jpa vote is owner)
    // Voter is the parent (inverse side), Vote is the owner (child side)
    //@OneToOne:----> One Voter can have only one Vote and one Vote belongs to only one Voter
    //mappedBy = "voter" mean  it tell to jpa I am not the owner of the relationship. The other side (Vote) manages the foreign key
    // cascade = CascadeType.ALL mean Saving a Voter also saves the related Vote and  Deleting a Voter also deletes the related Vote
    @OneToOne(mappedBy = "voter", cascade = CascadeType.ALL)
    @JsonIgnore
    private Vote vote;


}
