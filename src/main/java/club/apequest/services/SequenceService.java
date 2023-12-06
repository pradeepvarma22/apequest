package club.apequest.services;

import club.apequest.model.Sequence;
import club.apequest.repository.SequenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SequenceService {

    @Autowired
    private SequenceRepository sequenceRepository;

    public long getNextSequence(String sequenceName) {
        Sequence sequence = sequenceRepository.findBySequenceName(sequenceName);
        System.out.println("Before: " + sequence);

        if (sequence == null) {
            sequence = new Sequence();
            sequence.setSequenceName(sequenceName);
            sequence.setSeq(0);
        }

        long incrementedSeq = sequence.getSeq() + 1;
        sequence.setSeq(incrementedSeq);
        sequenceRepository.save(sequence);
        System.out.println("After :" + sequence);

        return incrementedSeq;
    }
}
