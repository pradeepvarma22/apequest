package club.apequest.config;

import club.apequest.data.Question;
import club.apequest.model.Quiz;
import club.apequest.repository.QuestionRepository;
import club.apequest.repository.QuizRepository;
import club.apequest.repository.SequenceRepository;
import club.apequest.services.PoolInfoService;
import club.apequest.services.SequenceService;
import club.apequest.utils.DummyData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StartupRunner implements CommandLineRunner {

    private final PoolInfoService poolInfoService;

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private SequenceRepository sequenceRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private SequenceService sequenceService;


    @Autowired
    public StartupRunner(PoolInfoService poolInfoService) {
        this.poolInfoService = poolInfoService;
    }

    @Override
    public void run(String... args) throws Exception {
        poolInfoService.fetchConnectionPoolStats();

        // Dummy questions
        DummyData dummyData = new DummyData();
        List<Question> questions = dummyData.getDummyQuestions();

        Quiz quiz = new Quiz();

        quiz.initialize(sequenceService);
        quiz.setCreatedBy("Vitalik Buterin");
        quiz.setQuizzTitle("Polygon Guild Event Bangalore DEC 2023");
        quiz.setQuestions(questions);
        quiz.setPricePool((Double) 3.0);

        quizRepository.save(quiz);
        System.out.println("-------------------------------------------------");
        System.out.println(quiz.toString());
        System.out.println(questions.toString());

    }
}