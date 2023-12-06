package club.apequest.model;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Document(collection = "questions")
public class Question {
    @Id
    private long questionNumber;
    private String text;
    private List<String> options;
    private List<String> correctAnswers;
    private String category;
    private String explanation;
    private String image;
    private List<String> tags;
    private int timeLimitInSeconds;

    @CreatedDate
    private Date createdAt;

    public long getQuestionNumber() {
        return questionNumber;
    }

    public void setQuestionNumber(long questionNumber) {
        this.questionNumber = questionNumber;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public List<String> getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(List<String> correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public int getTimeLimitInSeconds() {
        return timeLimitInSeconds;
    }

    public void setTimeLimitInSeconds(int timeLimitInSeconds) {
        this.timeLimitInSeconds = timeLimitInSeconds;
    }

    @Override
    public String toString() {
        return "Question{" + "questionNumber=" + questionNumber + ", text='" + text + '\'' + ", options=" + options + ", correctAnswers=" + correctAnswers + ", category='" + category + '\'' + ", explanation='" + explanation + '\'' + ", image='" + image + '\'' + ", tags=" + tags + ", timeLimitInSeconds=" + timeLimitInSeconds + ", createdAt=" + createdAt + '}';
    }
}
