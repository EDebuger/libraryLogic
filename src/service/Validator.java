package service;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.regex.Matcher;

public class Validator {

    //take only regular names, accepts no more than 15 characters
    public static boolean isValidName(String name) {
        return name.matches("^[\\p{L}]{1,15}$");
    }

    // these below are best for login
    public static boolean isValidEmail(String email) {
        return email.matches("[\\w.+-]+@[\\w-]+\\.[a-z]{2,}");
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("0\\d{2}[- ]?\\d{3}[- ]?\\d{2}[- ]?\\d{2}");
    }

    public static boolean isNumeric(String input) {
        return input.matches("\\d+");
    }

    // methods here for validating inputs for book insertion
}
