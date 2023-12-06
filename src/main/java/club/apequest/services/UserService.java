package club.apequest.services;

import club.apequest.data.UserRequest;
import club.apequest.model.User;
import club.apequest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public boolean createUser(UserRequest userData) {

        if (userRepo.findById(userData.getWalletAddress()) == null) {
            User user = new User();
            user.setWalletAddress(userData.getWalletAddress());
            user.setName(userData.getUserName());
            userRepo.save(user);
        }
        return true;
    }


}
