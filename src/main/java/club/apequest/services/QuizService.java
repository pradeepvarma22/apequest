package club.apequest.services;

import club.apequest.data.UserScores;
import club.apequest.model.Quiz;
import club.apequest.model.UserQuestionAttempt;
import club.apequest.mongoprojections.IQuizzBasicDetails;
import club.apequest.repository.QuizRepository;
import club.apequest.repository.UserQuestionAttemptRepository;
import club.apequest.utils.QuizStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ScheduledFuture;
import java.util.stream.Collectors;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private UserQuestionAttemptRepository userQuestionAttemptRepository;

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


    public List<UserScores> getUserScores(Long quizId) {
        Quiz quiz = getQuizzDetails(quizId);

        System.out.println("getUserScores ::"+ quiz.toString());

        Double pricePool = quiz.getPricePool();
        System.out.println("getUserScores ::"+ pricePool);
        System.out.println(userQuestionAttemptRepository);

        List<UserQuestionAttempt> userAttempts = userQuestionAttemptRepository.findByQuizId(quizId);

        System.out.println(userAttempts);

        Map<String, List<UserQuestionAttempt>> userAttemptsMap = new HashMap<>();
        for (UserQuestionAttempt attempt : userAttempts) {
            List<UserQuestionAttempt> attempts = userAttemptsMap.getOrDefault(attempt.getUserName(), new ArrayList<>());
            attempts.add(attempt);
            userAttemptsMap.put(attempt.getUserName(), attempts);
        }

        System.out.println("userAttemptsMap::");
        System.out.println(userAttemptsMap);

        Map<String, Long> userScores = new HashMap<>();
        for (Map.Entry<String, List<UserQuestionAttempt>> entry : userAttemptsMap.entrySet()) {
            long correctAttempts = entry.getValue().stream().filter(UserQuestionAttempt::isCorrect).count();
            userScores.put(entry.getKey(), correctAttempts);
        }
        System.out.println("userScores" + userScores);

        List<UserScores> userScoresResponses = new ArrayList<>();
        if (!userScores.isEmpty()) {
            long totalScore = userScores.values().stream().mapToLong(Long::longValue).sum();

            Map<String, Double> userAmounts = new HashMap<>();
            for (Map.Entry<String, Long> entry : userScores.entrySet()) {
                double amount = totalScore > 0 ? (entry.getValue() / (double) totalScore) * pricePool : 0.0;
                userAmounts.put(entry.getKey(), amount);
            }

            List<Map.Entry<String, Long>> sortedScores = userScores.entrySet().stream().sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue())).collect(Collectors.toList());

            for (Map.Entry<String, Long> entry : sortedScores) {
                UserScores response = new UserScores();
                response.setUserName(entry.getKey());
                response.setScore(String.valueOf(entry.getValue()));
                response.setAmount(String.valueOf(userAmounts.get(entry.getKey())));
                userScoresResponses.add(response);
            }
        }
        return userScoresResponses;
    }


}
