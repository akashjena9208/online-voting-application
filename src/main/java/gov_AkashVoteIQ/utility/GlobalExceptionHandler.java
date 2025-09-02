package gov_AkashVoteIQ.utility;

import gov_AkashVoteIQ.exception.DuplicateResourceException;
import gov_AkashVoteIQ.exception.ResourceNotFoundException;
import gov_AkashVoteIQ.exception.VoteNotAllowException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.Collections;


// This class handles exceptions globally for all controllers
// This annotation tells Spring to treat this class as a global exception handler
// It automatically registers this class as a bean, and applies to all controllers
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles ResourceNotFoundException thrown from anywhere in the application.
     *
     * @param ex the ResourceNotFoundException
     * @return structured error response with 404 status
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseStructure> handleResourceNotFoundException(ResourceNotFoundException ex) {
        // Creating a structured error response with HTTP status and message
        ErrorResponseStructure error = new ErrorResponseStructure(
                HttpStatus.NOT_FOUND.value(),   // statusCode
                ex.getMessage()                 // message
        );
        // Returning the error wrapped in a ResponseEntity with 404 status
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponseStructure> handleDuplicateResourceException(DuplicateResourceException ex) {
        ErrorResponseStructure error = new ErrorResponseStructure(
                HttpStatus.CONFLICT.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }


    @ExceptionHandler(VoteNotAllowException.class)
    public ResponseEntity<ErrorResponseStructure> handleVoteNotAllowedException(VoteNotAllowException ex) {
        ErrorResponseStructure error = new ErrorResponseStructure(
                HttpStatus.FORBIDDEN.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    //Gnarl for all of these
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGenericException(Exception ex, WebRequest request) {
        return new ResponseEntity<>(Collections.singletonMap("error", "Internal Server Error"), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    //if validation failed
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return new ResponseEntity<>(Collections.singletonMap("error", "Invalid type for parameter: " + ex.getName()), HttpStatus.BAD_REQUEST);
    }



}




