package club.apequest.data;

public class UserDataEvent {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "UserDataEvent{" + "name='" + name + '\'' + '}';
    }
}
