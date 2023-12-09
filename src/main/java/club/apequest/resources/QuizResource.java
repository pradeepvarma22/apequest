package club.apequest.resources;

import club.apequest.data.UserScores;
import club.apequest.mongoprojections.IQuizzBasicDetails;
import club.apequest.services.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizResource {
    private QuizService quizService;

    @Autowired
    public QuizResource(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/validate-id/{quizId}")
    public boolean validateQuizById(@PathVariable Long quizId) {
        return quizService.validateById(quizId);
    }

    @GetMapping("/quiz-details/{quizId}")
    public IQuizzBasicDetails getBasicQuizzDetails(@PathVariable Long quizId) {
        System.out.println(quizService.getBasicQuizzDetails(quizId));
        return quizService.getBasicQuizzDetails(quizId);
    }

    @GetMapping("/scores/{quizId}")
    public List<UserScores> getSortedUserAttemptsByScore(@PathVariable Long quizId) {
        System.out.println("getSortedUserAttemptsByScore" + quizId);
        return quizService.getUserScores(quizId);
    }

}
