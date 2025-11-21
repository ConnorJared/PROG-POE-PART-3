import java.util.regex.Pattern;
import java.util.HashMap;

public class Login {

    private HashMap<String, User> users = new HashMap<>();

    public boolean isValidUsername(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    public boolean isValidPassword(String password) {
        boolean length = password.length() >= 8;
        boolean upper = Pattern.compile("[A-Z]").matcher(password).find();
        boolean number = Pattern.compile("[0-9]").matcher(password).find();
        boolean special = Pattern.compile("[^a-zA-Z0-9]").matcher(password).find();
        return length && upper && number && special;
    }

    public boolean isValidCellphone(String cellphone) {
        return Pattern.matches("^\\+27\\d{9}$", cellphone);
    }

    public boolean register(String username, String password, String cell, String first, String last) {
        if (!isValidUsername(username)) {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
            return false;
        }
        if (!isValidPassword(password)) {
            System.out.println("Password is not correctly formatted; please ensure password contained at least 8 characters, a capital letter, a number and a special character");
            return false;
        }
        if (!isValidCellphone(cell)) {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code");
            return false;
        }

        users.put(username, new User(first, last, username, password, cell));
        return true;
    }

    public String login(String username, String password) {
        if (!users.containsKey(username)) {
            return "Username or password incorrect, please try again.";
        }

        User u = users.get(username);

        if (u.getPassword().equals(password)) {
            return "Welcome " + u.getFirstName() + ", " + u.getLastName() +
                   " it is great to see you again.";
        }

        return "Username or password incorrect, please try again.";
    }
}
