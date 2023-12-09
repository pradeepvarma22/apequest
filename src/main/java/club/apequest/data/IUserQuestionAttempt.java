package club.apequest.data;

public class IUserQuestionAttempt {
    private String walletAddress;
    private String answer;
    private Long quizzId;
    private String questionId;

    private String userName;


    public IUserQuestionAttempt(String walletAddress, String answer, Long quizzId, String questionId, String userName) {
        this.walletAddress = walletAddress;
        this.answer = answer;
        this.quizzId = quizzId;
        this.questionId = questionId;
        this.userName = userName;
    }

    public String getWalletAddress() {
        return walletAddress;
    }

    public void setWalletAddress(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public Long getQuizzId() {
        return quizzId;
    }

    public void setQuizzId(Long quizzId) {
        this.quizzId = quizzId;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "IUserQuestionAttempt{" + "walletAddress='" + walletAddress + '\'' + ", answer='" + answer + '\'' + ", quizzId='" + quizzId + '\'' + ", questionId=" + questionId + '}';
    }
}
