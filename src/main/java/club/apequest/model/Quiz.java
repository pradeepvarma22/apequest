package club.apequest.model;

import club.apequest.data.Question;
import club.apequest.services.SequenceService;
import club.apequest.utils.QuizStatus;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Document(collection = "quizzes")
public class Quiz {
    @Id
    private Long gamePin;
    private int currentQuestionIndex = 1;

    private String quizzTitle;

    private Double pricePool;

    private List<Question> questions = new ArrayList<>();
    private String createdBy;
    @CreatedDate
    private Date createdAt;
    @DBRef
    private List<User> participants = new ArrayList<>();
    private QuizStatus status = QuizStatus.NOT_STARTED;

    public void initialize(SequenceService sequenceService) {
        this.gamePin = sequenceService.getNextSequence("quiz_sequence");
        this.participants = new ArrayList<>();
        this.questions = new ArrayList<>();
    }

    public long getGamePin() {
        return gamePin;
    }

    public String getQuizzTitle() {
        return quizzTitle;
    }

    public void setQuizzTitle(String quizzTitle) {
        this.quizzTitle = quizzTitle;
    }

    public void setGamePin(long gamePin) {
        this.gamePin = gamePin;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public void setCurrentQuestionIndex(int currentQuestionIndex) {
        this.currentQuestionIndex = currentQuestionIndex;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

    public void addQuestion(Question question) {
        this.questions.add(question);
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public List<User> getParticipants() {
        return participants;
    }

    public void setParticipants(List<User> participants) {
        this.participants = participants;
    }

    public QuizStatus getStatus() {
        return status;
    }

    public void setStatus(QuizStatus status) {
        this.status = status;
    }

    public void setGamePin(Long gamePin) {
        this.gamePin = gamePin;
    }

    public Double getPricePool() {
        return pricePool;
    }

    public void setPricePool(Double pricePool) {
        this.pricePool = pricePool;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Quiz{" + "gamePin=" + gamePin + ", currentQuestionIndex=" + currentQuestionIndex + ", questions=" + questions + ", createdBy='" + createdBy + '\'' + ", createdAt=" + createdAt + ", participants=" + participants + ", status=" + status + '}';
    }
}
