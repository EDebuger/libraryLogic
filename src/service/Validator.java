package service;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.regex.Matcher;

public class Validator {

    //take only regular names, accepts no more than 15 characters
    public static boolean isValidName(String name) {
        return name.matches("^[\\p{L}]{1,15}$");
    }
    public static boolean isValidPass(String pass) {
        return pass.matches("^(?=\\S+$).{12,}$"); // no whitespace allowed, 12 characters max
    }

    // these below are best for login
    public static boolean isValidEmail(String email) {
        return email.matches("[\\w.+-]+@[\\w-]+\\.[a-z]{2,}");
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("0\\d{2}[- ]?\\d{3}[- ]?\\d{2}[- ]?\\d{2}");
    }
    public static boolean isValidISBN(String isbn) {
        return isbn.matches("^(?:ISBN(?:-13)?:? )?(?=[0-9]{13}$|(?=(?:[0-9]+[- ]){4})[- 0-9]{17}$)\n" +
                "97[89][- ]?[0-9]{1,5}[- ]?[0-9]+[- ]?[0-9]+[- ]?[0-9]$");
    }

    public static boolean isValidYear(String year) {
        return year.matches("^[12][0-9]{3}$");
    }

    // just to check if it's solely a number
    public static boolean isNumeric(String input) {
        return input.matches("\\d+");
    }

    // methods here for validating inputs for book insertion
}
