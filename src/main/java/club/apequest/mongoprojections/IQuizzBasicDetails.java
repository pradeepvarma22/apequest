package club.apequest.mongoprojections;

import club.apequest.utils.QuizStatus;

import java.util.Date;

public interface IQuizzBasicDetails {
    Long getGamePin();
    String getQuizzTitle();
    String getCreatedBy();
    Date getCreatedAt();
    QuizStatus getStatus();
}
