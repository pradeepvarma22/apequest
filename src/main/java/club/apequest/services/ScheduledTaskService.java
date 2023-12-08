package club.apequest.services;

import club.apequest.data.Question;
import club.apequest.model.Quiz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Service
public class ScheduledTaskService {
    private final QuestionBroadcastService questionBroadcastService;
    private final Map<Long, ScheduledFuture<?>> quizScheduledFutures = new HashMap<>();
    private final ScheduledThreadPoolExecutor executor = new ScheduledThreadPoolExecutor(10);

    private final QuizService quizService;


    @Autowired
    public ScheduledTaskService(QuestionBroadcastService questionBroadcastService, QuizService quizService) {
        this.questionBroadcastService = questionBroadcastService;
        this.quizService = quizService;
    }

    public void startQuiz(Long quizId) {
        scheduleQuizBroadcast(quizId);
    }

    public void stopQuiz(Long quizId) {

        cancelQuizBroadcast(quizId);
    }


    private void scheduleQuizBroadcast(Long quizId) {
        System.out.println("scheduleQuizBroadcast " + quizId);
        // TODO: scheduleAtFixedRate  vs scheduleWithFixedDelay
        ScheduledFuture<?> scheduledFuture = executor.scheduleAtFixedRate(() -> {
            Question nextQuestion = getNextQuestionForQuiz(quizId);
            questionBroadcastService.broadcastQuestion(quizId, nextQuestion);
            System.out.println("nextQuestion " + nextQuestion);

            if (nextQuestion != null && nextQuestion.isLastQuestion()) {
                quizScheduledFutures.get(quizId).cancel(true);
                return;
            }

        }, 0, 15, TimeUnit.SECONDS);

        quizScheduledFutures.put(quizId, scheduledFuture);
        System.out.println("quizScheduledFutures");
    }

    private void cancelQuizBroadcast(Long quizId) {
        ScheduledFuture<?> scheduledFuture = quizScheduledFutures.get(quizId);
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            quizScheduledFutures.remove(quizId);
        }
    }

    private Question getNextQuestionForQuiz(Long quizId) {
        Quiz quiz = quizService.getQuizzDetails(quizId);
        int currentQuestionIndex = quiz.getCurrentQuestionIndex();
        --currentQuestionIndex;
        Question question = quiz.getQuestions().get(currentQuestionIndex);
        quiz.setCurrentQuestionIndex(currentQuestionIndex + 1);
        quizService.saveQuizz(quiz);
        return question;
    }
}
