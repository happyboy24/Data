package entities;

public abstract class User {
    private String username;
    private String password;
    private int userId;
    private boolean isLoggedIn;
    private static int count;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLoggedIn = false;
        this.userId = generateUserID();
    }

    public boolean login(String username, String password) {
        return validatedDetails(username, password);
    }

    public void logOut() {
        isLoggedIn = false;
    }

    private boolean validatedDetails(String username, String password) {
        if (this.username.equals(username) && this.password.equals(password)) {
            this.isLoggedIn = true;
            return true;
        }
        return false;
    }

    public abstract String getRole();

    private static int generateUserID() {
        return count++;
    }

    public String getUsername() {
        return username;
    }

    public int getUserId() {
        return userId;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}