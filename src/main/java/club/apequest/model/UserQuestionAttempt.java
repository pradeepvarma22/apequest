package club.apequest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "user_question_attempts")
public class UserQuestionAttempt {

    @Id
    private String id;
    private Long quizId;

    private String userId;

    private String userName;
    private String questionId;
    private boolean attempted;
    private boolean isCorrect;
    private String attemptedOption;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getQuizId() {
        return quizId;
    }

    public void setQuizId(Long quizId) {
        this.quizId = quizId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public boolean isAttempted() {
        return attempted;
    }

    public void setAttempted(boolean attempted) {
        this.attempted = attempted;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }

    public String getAttemptedOption() {
        return attemptedOption;
    }

    public void setAttemptedOption(String attemptedOption) {
        this.attemptedOption = attemptedOption;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "UserQuestionAttempt{" + "id='" + id + '\'' + ", quizId='" + quizId + '\'' + ", userId='" + userId + '\'' + ", questionId='" + questionId + '\'' + ", attempted=" + attempted + ", isCorrect=" + isCorrect + ", attemptedOption='" + attemptedOption + '\'' + '}';
    }
}
