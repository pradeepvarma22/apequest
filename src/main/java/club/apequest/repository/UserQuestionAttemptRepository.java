package club.apequest.repository;

import club.apequest.model.UserQuestionAttempt;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserQuestionAttemptRepository extends MongoRepository<UserQuestionAttempt, String> {

}
