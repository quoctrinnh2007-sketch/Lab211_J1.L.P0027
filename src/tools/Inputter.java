package tool;

import java.util.UUID;
import java.util.Scanner;
import collections.MountainList;

public class Inputter {

    
    private static final Scanner SC = new Scanner(System.in);

    Boolean check = false;
    int choice = 0;

    public static String inputCampus() {
        int choice;
        String campus = "";
        do {
            System.out.println("Choose your campus: ");
            choice = SC.nextInt();
            SC.nextLine(); // consume newline
            switch (choice) {
                case 1:
                    campus = "HE";
                    break;
                case 2:
                    campus = "SE";
                    break;
                case 3:
                    campus = "DE";
                    break;
                case 4:
                    campus = "QE";
                    break;
                case 5:
                    campus = "CE";
                    break;
                default:
                    System.out.println("Invalid choice! Please choose again!!!");
                    break;
            }
        } while (choice < 1 || choice > 5);
        return campus;
    }

    public static String getStudentID() {
        String randomNumber = UUID.randomUUID().toString().replaceAll("[^0-9]", "");
        String id = randomNumber.substring(0, 6);
        return inputCampus() + id;
    }

    public static boolean isValid(String input, String regex) {
        return input.matches(regex);
    }

    private static String inputAndLoop(String message, String pattern) {
        String result;
        while (true) {
            System.out.print(message);
            result = SC.nextLine().trim();
            if (isValid(result, pattern)) {
                return result;
            }
            System.out.println("Invalid input, please try again!");
        }
    }

    public static String inputName() {
        return inputAndLoop("Enter your name: ", Acceptable.NAME_VALID);
    }

    public static String inputPhoneNumber() {
        return inputAndLoop("Enter your phone number: ", Acceptable.PHONE_VALID);
    }

    public static String inputEmail() {
        return inputAndLoop("Enter your email: ", Acceptable.EMAIL_VALID);
    }

    public static double tuitionFee(String phoneNumber) {
        double tuition = 6000000;
        if (isValid(phoneNumber, Acceptable.VIETTEL_VALID)
                || isValid(phoneNumber, Acceptable.VNPT_VALID)) {
            tuition = 6_000_000 * 0.65;
        }
        return tuition;
    }

    public static String mountainCode() {
        String mountainCode;
        while (true) {
            System.out.println("Choose your mountain code: ");
            mountainCode = SC.nextLine();
            if (MountainList.isValidMountainCode(mountainCode)) {
                break;
            } else {
                System.out.println("Invalid mountain code! TRY AGAIN!!!");
            }
        }
        return "MT" + mountainCode;
    }

    public String Capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder capitalizeWords = new StringBuilder();
        String[] words = str.split("\\s+");
        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }
            String capitalizeWord = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            if (capitalizeWords.length() > 0) {
                capitalizeWords.append(" ");
            }
            capitalizeWords.append(capitalizeWord);
        }
        return capitalizeWords.toString();
    }
}
