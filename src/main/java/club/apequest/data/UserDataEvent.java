package club.apequest.data;

import java.util.Objects;

public class UserDataEvent {
    private String userName;
    private String walletAddress;
    private String gamePin;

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

    public String getGamePin() {
        return gamePin;
    }

    public void setGamePin(String gamePin) {
        this.gamePin = gamePin;
    }

    @Override
    public String toString() {
        return "UserDataEvent{" + "userName='" + userName + '\'' + ", walletAddress='" + walletAddress + '\'' + ", gamePin='" + gamePin + '\'' + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserDataEvent that = (UserDataEvent) o;
        return Objects.equals(userName, that.userName) && Objects.equals(walletAddress, that.walletAddress) && Objects.equals(gamePin, that.gamePin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, walletAddress, gamePin);
    }

}
