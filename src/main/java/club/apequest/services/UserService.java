package club.apequest.services;

import club.apequest.data.UserRequest;
import club.apequest.model.User;
import club.apequest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public User createUser(UserRequest userData) {
        Optional<User> userOptional = userRepo.findById(userData.getWalletAddress());

        if (userOptional.isPresent()) {
            User existingUser = userOptional.get();
            existingUser.setName(userData.getUserName());
            return userRepo.save(existingUser);
        } else {
            User newUser = new User();
            newUser.setWalletAddress(userData.getWalletAddress());
            newUser.setName(userData.getUserName());
            return userRepo.save(newUser);
        }
    }

    public User getUserByWalletAddress(String walletAddress) {
        Optional<User> userOptional = userRepo.findById(walletAddress);
        if (userOptional.isPresent()) {
            return userOptional.get();
        } else {
            throw new NoSuchElementException("User with wallet address " + walletAddress + " not found");
        }
    }

}
