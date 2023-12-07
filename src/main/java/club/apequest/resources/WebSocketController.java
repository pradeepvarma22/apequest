package club.apequest.resources;

import club.apequest.data.UserDataEvent;
import club.apequest.model.Quiz;
import club.apequest.repository.QuizRepository;
import club.apequest.utils.QuizStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Controller
public class WebSocketController {

    @Autowired
    private QuizRepository quizRepo;

    private final SimpMessagingTemplate messagingTemplate;

    HashMap<String, Set<UserDataEvent>> waitingPageSocketData = new HashMap<>();

    public WebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/updateUserData")
    public void handleUserDataUpdate(@Payload UserDataEvent message) {
        if (!waitingPageSocketData.containsKey(message.getGamePin())) {
            waitingPageSocketData.put(message.getGamePin(), new HashSet<>());
        }
        waitingPageSocketData.get(message.getGamePin()).add(message);
        messagingTemplate.convertAndSend("/topic/waiting-page-new-user", waitingPageSocketData.get(message.getGamePin()));
    }

    // http://localhost:8080/start-quiz/5
    @GetMapping("/start-quiz/{quizId}")
    public String startQuizz(@PathVariable Long quizId) {
        Optional<Quiz> quizOptional = quizRepo.findById(quizId);
        Quiz quiz = quizOptional.get();
//        if (quiz.getStatus() == QuizStatus.NOT_STARTED) {
//        } else {
//            System.out.println("Already started or data not found" + quizId);
//        }

        quiz.setStatus(QuizStatus.STARTED);
        quizRepo.save(quiz);
        messagingTemplate.convertAndSend("/topic/start-quiz-" + quizId, "START");
        System.out.println("Started" + quizId);

        return "ok";
    }

}

