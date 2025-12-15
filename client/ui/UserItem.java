package client.model;

public class UserItem {

    public final int id;
    public final String login;

    public UserItem(int id, String login) {
        this.id = id;
        this.login = login;
    }

    @Override
    public String toString() {
        return login;
    }
}
