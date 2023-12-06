package club.apequest.data;


public class UserName {

    private String userName;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "UserName{" + "userName='" + userName + '\'' + '}';
    }
}
