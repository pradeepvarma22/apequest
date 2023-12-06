package club.apequest.repository;

import club.apequest.model.Sequence;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SequenceRepository extends MongoRepository<Sequence, String> {


    Sequence findBySequenceName(String sequenceName);
}