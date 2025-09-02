package gov_AkashVoteIQ.utility;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponseStructure{
    private int statusCode;
    private String message;
}
