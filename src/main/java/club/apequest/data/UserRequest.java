package club.apequest.data;

public class UserRequest {
    private String walletAddress;
    private String userName;

    public String getWalletAddress() {
        return walletAddress;
    }

    public void setWalletAddress(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "UserRequest{" + "walletAddress='" + walletAddress + '\'' + ", userName='" + userName + '\'' + '}';
    }
}
