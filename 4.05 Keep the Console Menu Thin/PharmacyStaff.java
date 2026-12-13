public class PharmacyStaff {
    private final String username;
    private final String password;

    public PharmacyStaff(String username, String password) {
        this.username = Validation.requireText(username, "Username");
        this.password = Validation.requireText(password, "Password");
    }

    public boolean login(String enteredUsername, String enteredPassword) {
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }
}

