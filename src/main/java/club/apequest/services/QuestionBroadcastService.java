package club.apequest.services;

import club.apequest.data.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class QuestionBroadcastService {
    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    public QuestionBroadcastService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void broadcastQuestion(Long quizzId, Question question) {
        String topic = "/topic/question/" + quizzId;
        messagingTemplate.convertAndSend(topic, question);
    }

}
