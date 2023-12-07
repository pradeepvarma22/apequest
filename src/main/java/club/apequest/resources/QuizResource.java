package club.apequest.resources;

import club.apequest.mongoprojections.IQuizzBasicDetails;
import club.apequest.services.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        return quizService.getBasicQuizzDetails(quizId);
    }

}
