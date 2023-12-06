package club.apequest.repository;

import club.apequest.model.Quiz;
import club.apequest.mongoprojections.IQuizzBasicDetails;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface QuizRepository extends MongoRepository<Quiz, Long> {

    IQuizzBasicDetails findByGamePin(long gamePin);
}
