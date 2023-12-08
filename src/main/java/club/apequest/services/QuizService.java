package club.apequest.services;

import club.apequest.model.Quiz;
import club.apequest.mongoprojections.IQuizzBasicDetails;
import club.apequest.repository.QuizRepository;
import club.apequest.utils.QuizStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ScheduledFuture;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    private final Map<Long, ScheduledFuture<?>> quizScheduledFutures = new HashMap<>();

    public IQuizzBasicDetails getBasicQuizzDetails(Long quizId) {
        return quizRepository.findByGamePin(quizId);
    }

    public boolean validateById(Long quizId) {
        Optional<Quiz> quizOptional = quizRepository.findById(quizId);
        if (quizOptional.isPresent()) {
            Quiz quiz = quizOptional.get();
            return quiz.getStatus() == QuizStatus.NOT_STARTED;
        }
        return false;
    }


    public boolean startQuizAllowed(Long quizId) {
        Optional<Quiz> quizOptional = quizRepository.findById(quizId);
        if (quizOptional.isPresent()) {
            //TODO: check STATUS If Quizz Already Started
            Quiz quiz = quizOptional.get();
            quiz.setStatus(QuizStatus.STARTED);
            quizRepository.save(quiz);
            return true;
        }
        System.out.println("QuizzId Not Present");
        return false;
    }

    public Quiz getQuizzDetails(Long quizId) {
        Optional<Quiz> quiz = quizRepository.findById(quizId);
        return quiz.get();
    }

    public void saveQuizz(Quiz quiz) {
        quizRepository.save(quiz);
    }
}
