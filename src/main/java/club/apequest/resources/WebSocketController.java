package club.apequest.resources;

import club.apequest.data.UserDataEvent;
import club.apequest.data.UserName;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;
import org.springframework.boot.jackson.JsonObjectDeserializer;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.io.DataInput;
import java.util.*;

@Controller
public class WebSocketController {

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
        messagingTemplate.convertAndSend("/topic/waiting-page-new-user", waitingPageSocketData);
    }
}

