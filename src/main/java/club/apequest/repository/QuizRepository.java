package club.apequest.repository;

import club.apequest.model.Quiz;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface QuizRepository extends MongoRepository<Quiz, Long> {
}
