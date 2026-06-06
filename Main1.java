class UserAccount {
    private String username;
    private String password;

    public UserAccount(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

class SecurityValidator {

    public boolean isValid(UserAccount user) {
        String password = user.getPassword();

        if (password.length() < 8) {
            return false;
        }

        boolean hasDigit = false;
        boolean hasUppercase = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isDigit(ch)) {
                hasDigit = true;
            }

            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            }
        }

        return hasDigit && hasUppercase;
    }
}

public class Main1 {
    public static void main(String[] args) {

        UserAccount user = new UserAccount("Anchal", "Anchal123");

        SecurityValidator validator = new SecurityValidator();

        System.out.println("Username: " + user.getUsername());
        System.out.println("Password: " + user.getPassword());

        if (validator.isValid(user)) {
            System.out.println("Password is VALID");
        } else {
            System.out.println("Password is INVALID");
        }
    }
}