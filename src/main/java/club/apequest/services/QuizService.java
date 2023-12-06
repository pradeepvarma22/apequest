package club.apequest.services;

import club.apequest.model.Quiz;
import club.apequest.mongoprojections.IQuizzBasicDetails;
import club.apequest.repository.QuizRepository;
import club.apequest.utils.QuizStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class QuizService {

    private QuizRepository quizRepository;

    @Autowired
    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public IQuizzBasicDetails getBasicQuizzDetails(Long quizId) {
        return quizRepository.findByGamePin(quizId);
    }

    public boolean validateById(long quizId) {
        Optional<Quiz> quizOptional = quizRepository.findById(quizId);
        if (quizOptional.isPresent()) {
            Quiz quiz = quizOptional.get();
            return quiz.getStatus() == QuizStatus.NOT_STARTED;
        }
        return false;
    }
}
