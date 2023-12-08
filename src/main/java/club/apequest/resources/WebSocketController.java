package club.apequest.resources;

import club.apequest.data.UserDataEvent;
import club.apequest.repository.QuizRepository;
import club.apequest.services.QuizService;
import club.apequest.services.ScheduledTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

@Controller
public class WebSocketController {

    @Autowired
    private QuizRepository quizRepo;

    @Autowired
    private ScheduledTaskService scheduledTaskService;

    @Autowired
    private QuizService quizService;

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

        if (quizService.startQuizAllowed(quizId)) {
            messagingTemplate.convertAndSend("/topic/start-quiz-" + quizId, "START");
            scheduledTaskService.startQuiz(quizId);
            System.out.println("Started" + quizId);
            return "true";
        }
        return "false";
    }

}

