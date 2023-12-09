package club.apequest.data;

public class UserScores {
    String userName;
    String score;

    String walletAddress;
    String amount;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getWalletAddress() {
        return walletAddress;
    }

    public void setWalletAddress(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "UserScores{" + "userName='" + userName + '\'' + ", walletAddress='" + walletAddress + '\'' + ", score='" + score + '\'' + ", amount='" + amount + '\'' + '}';
    }
}
