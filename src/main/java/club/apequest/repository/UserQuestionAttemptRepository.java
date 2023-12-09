package club.apequest.repository;

import club.apequest.data.IUserQuestionAttempt;
import club.apequest.model.UserQuestionAttempt;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface UserQuestionAttemptRepository extends MongoRepository<UserQuestionAttempt, Long> {
    List<UserQuestionAttempt> findByQuizId(Long quizzId);


}
