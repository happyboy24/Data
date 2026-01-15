package dsa;

public class Guest extends Hotel {
    private String name;
    private String phone;
    private String email;

    public Guest() {

    }

    public void setName(String name) {
        for (char c : name.toCharArray()) {
            if (!Character.isLetter(c)) {
                if (Character.isWhitespace(c)) {
                    continue;
                }
                throw new IllegalArgumentException("Name must contain only letters");
            }
        }
        this.name = name;
    }


    public void setPhoneNumber(String number) {
        if (number.length() != 11) {
            throw new IllegalArgumentException("Phone number must be 11 digits");
        }
        for (char c : number.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("Phone number must contain only numbers");
            }
            this.phone = number;
        }
    }

    public void setEmail(String email) {
        if (email == null || !email.matches(" ")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email;
    }

    public String getName() { return name; }
    public String getPhoneNumber() { return phone; }
    public String getEmail() { return email; }

    public String getDetails() {
        return String.format("Name: %s\nPhone: %s\nEmail: %s", name, phone, email);
    }
}
