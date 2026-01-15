package entities;

import java.util.Random;

public class Admin extends User {
    private String adminId;
    private static int counter = 0;

    public Admin(String username, String password) {
        super(username, password);
        this.adminId = generateAdminId();
    }

    private static String generateAdminId() {
        return "admin " + counter++;
    }

    public String getAdminId() {
        return adminId;
    }

    @Override
    public String getRole() {
        return "admin";
    }

}
