package club.apequest.resources;

import club.apequest.data.UserDataEvent;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    @MessageMapping("/waiting-page-new-user")
    public void handleNewUserData(@Payload UserDataEvent updatedUserData) {
        try {

            System.out.println("Received user ID: " + updatedUserData);
        } catch (NumberFormatException e) {
            System.err.println("Invalid user ID format: " + updatedUserData);
        }
    }
}
