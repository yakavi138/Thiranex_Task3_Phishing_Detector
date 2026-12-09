import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        int score = 0;

        // 1. Length check
        boolean hasLength = password.length() >= 8;
        if (hasLength) {
            score++;
        } else {
            System.out.println("- Password at least 8 characters irukanum");
        }

        // 2. Uppercase check
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        String specialChars = "!@#$%^&*";

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                hasUpper = true;
            } else if (c >= 'a' && c <= 'z') {
                hasLower = true;
            } else if (c >= '0' && c <= '9') {
                hasDigit = true;
            } else if (specialChars.contains(String.valueOf(c))) {
                hasSpecial = true;
            }
        }

        if (hasUpper) {
            score++;
        } else {
            System.out.println("- Oru Capital letter (A-Z) add pannu");
        }

        if (hasLower) {
            score++;
        } else {
            System.out.println("- Oru small letter (a-z) add pannu");
        }

        if (hasDigit) {
            score++;
        } else {
            System.out.println("- Oru number (0-9) add pannu");
        }

        if (hasSpecial) {
            score++;
        } else {
            System.out.println("- Oru special character (@, #, $) add pannu");
        }

        // Result
        String result;
        if (score <= 2) {



            
            result = "Weak";
        } else if (score <= 4) {
            result = "Medium";
        } else {
            result = "Strong";
        }

        System.out.println("Password Strength: " + result + " - Score: " + score + "/5");

        sc.close();
    }
}