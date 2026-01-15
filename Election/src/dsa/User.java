package dsa;

public class User {
    private String id;
    private String name;
    private String email;
    private String password;

    // Fixed: removed duplicate getId() method
    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;           // ← fixed: return actual field, not hardcoded value
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public boolean authenticate(String id, String password) {
        return this.id != null &&
                this.id.equals(id) &&
                this.password != null &&
                this.password.equals(password);
    }

    public void resetEmail(String email) {
        this.email = email;
    }
}