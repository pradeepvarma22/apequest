package club.apequest.services;

import club.apequest.data.IUserQuestionAttempt;
import club.apequest.data.Question;
import club.apequest.model.Quiz;
import club.apequest.model.UserQuestionAttempt;
import club.apequest.repository.QuizRepository;
import club.apequest.repository.UserQuestionAttemptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserQuestionAttemptService {

    private UserQuestionAttemptRepository userQuestionAttemptRepository;

    private QuizRepository quizRepository;

    @Autowired
    public UserQuestionAttemptService(UserQuestionAttemptRepository userQuestionAttemptRepository, QuizRepository quizRepository) {
        this.userQuestionAttemptRepository = userQuestionAttemptRepository;
        this.quizRepository = quizRepository;
    }

    public void saveAttempt(IUserQuestionAttempt attempt) {
        Optional<Quiz> quiz = quizRepository.findById(attempt.getQuizzId());
        Question searchQuestion = quiz.get().getQuestions().stream()
                .filter(question -> String.valueOf(question.getQuestionNumber()).equals(attempt.getQuestionId()))
                .findFirst()
                .orElse(null);

        UserQuestionAttempt usq = new UserQuestionAttempt();
        usq.setQuestionId(attempt.getQuestionId());
        usq.setAttempted(true);
        usq.setAttemptedOption(attempt.getAnswer());
        usq.setUserId(attempt.getWalletAddress());
        usq.setId(UUID.randomUUID().toString());
        usq.setUserName(attempt.getUserName());
        usq.setQuizId(attempt.getQuizzId());

        boolean isOptionCorrect = searchQuestion.getCorrectAnswers().stream()
                .anyMatch(correctAnswer -> correctAnswer.equalsIgnoreCase(attempt.getAnswer()));

        usq.setCorrect(isOptionCorrect);

        System.out.println("isOptionCorrect:: " + isOptionCorrect);

        userQuestionAttemptRepository.save(usq);
        System.out.println("saveAttempt" + attempt.getWalletAddress() + " for question " + attempt.getQuestionId());
    }

}
