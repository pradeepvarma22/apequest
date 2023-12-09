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
import java.util.concurrent.atomic.AtomicBoolean;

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
        AtomicBoolean isFirstQuestion = new AtomicBoolean(true);

        ScheduledFuture<?> scheduledFuture = executor.scheduleAtFixedRate(() -> {
            Question nextQuestion;

            if (isFirstQuestion.getAndSet(false)) {
                // Delay for the first question (1 second)
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                nextQuestion = getNextQuestionForQuiz(quizId);
            } else {
                // Subsequent questions follow the 15-second interval
                nextQuestion = getNextQuestionForQuiz(quizId);
            }

            questionBroadcastService.broadcastQuestion(quizId, nextQuestion);
            System.out.println("nextQuestion " + nextQuestion);

            if (nextQuestion != null && nextQuestion.isLastQuestion()) {
                quizScheduledFutures.get(quizId).cancel(true);
                return;
            }
        }, 0, 15, TimeUnit.SECONDS); // Fixed interval after the first question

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
        Question question = quiz.getQuestions().get(currentQuestionIndex - 1);
        quiz.setCurrentQuestionIndex(currentQuestionIndex + 1);
        quizService.saveQuizz(quiz);
        return question;
    }
}
