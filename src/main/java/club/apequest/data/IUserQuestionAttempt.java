package club.apequest.data;

public class IUserQuestionAttempt {
    private String walletAddress;
    private String answer;
    private String quizzId;
    private String questionId;


    public IUserQuestionAttempt(String walletAddress, String answer, String quizzId, String questionId) {
        this.walletAddress = walletAddress;
        this.answer = answer;
        this.quizzId = quizzId;
        this.questionId = questionId;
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

    public String getQuizzId() {
        return quizzId;
    }

    public void setQuizzId(String quizzId) {
        this.quizzId = quizzId;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    @Override
    public String toString() {
        return "IUserQuestionAttempt{" + "walletAddress='" + walletAddress + '\'' + ", answer='" + answer + '\'' + ", quizzId='" + quizzId + '\'' + ", questionId=" + questionId + '}';
    }
}
