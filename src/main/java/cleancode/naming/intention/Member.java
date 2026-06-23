package cleancode.naming.intention;

public class Member {

    private final String username;
    private final boolean active;

    public Member(String username, boolean active) {
        this.username = username;
        this.active = active;
    }

    public String getUsername() {
        return username;
    }

    public boolean isActive() {
        return active;
    }
}
