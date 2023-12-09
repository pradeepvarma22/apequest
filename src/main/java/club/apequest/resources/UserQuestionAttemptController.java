package club.apequest.resources;

import club.apequest.data.IUserQuestionAttempt;
import club.apequest.model.UserQuestionAttempt;
import club.apequest.services.UserQuestionAttemptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attempts")
public class UserQuestionAttemptController {

    private final UserQuestionAttemptService userQuestionAttemptService;

    @Autowired
    public UserQuestionAttemptController(UserQuestionAttemptService userQuestionAttemptService) {
        this.userQuestionAttemptService = userQuestionAttemptService;
    }

    @PostMapping("/submit")
    public ResponseEntity<String> submitQuestionAttempt(@RequestBody IUserQuestionAttempt attempt) {
        try {
            System.out.println(attempt);
            userQuestionAttemptService.saveAttempt(attempt);
            return ResponseEntity.ok("Attempt submitted successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to submit attempt.");
        }
    }
}
