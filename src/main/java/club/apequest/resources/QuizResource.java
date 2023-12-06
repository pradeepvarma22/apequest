package club.apequest.resources;

import club.apequest.mongoprojections.IQuizzBasicDetails;
import club.apequest.services.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/quiz")
public class QuizResource {
    private QuizService quizService;

    @Autowired
    public QuizResource(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/validate-id")
    public boolean validateQuizById(@RequestBody long quizId) {
        return quizService.validateById(quizId);
    }

    @GetMapping("/quiz-details")
    public IQuizzBasicDetails getBasicQuizzDetails(@RequestParam("quizId") long quizId) {
        return quizService.getBasicQuizzDetails(quizId);
    }
}
