package gov_AkashVoteIQ.dto;

import lombok.Data;

@Data
public class ElectionResponoseDTO {
    private  String electionName;
    private int totalVotes;
    private  long winnerId;
    private  int winnerVotes;
}
