package club.apequest.resources;

import club.apequest.data.UserRequest;
import club.apequest.model.User;
import club.apequest.repository.UserQuestionAttemptRepository;
import club.apequest.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserResource {

    private final UserService userService;


    @Autowired
    public UserResource(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create-user-if-not-exists")
    public boolean createUserIfNotExists(@RequestBody UserRequest user) {
        System.out.println(user.toString());
        userService.createUser(user);
        return true;
    }

    @GetMapping("/get-user-data")
    public UserRequest getUserByWalletAddress(@RequestParam("walletAddress") String walletAddress) {
        System.out.println("getUserByWalletAddress" + walletAddress);
        System.out.println(userService.getUserByWalletAddress(walletAddress));
        return userService.getUserByWalletAddress(walletAddress);
    }
}
