// Importing required libraries
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.io.*;

public class md5 {

    // ===================== INPUT FUNCTION =====================
    public static String inputData(Scanner sc) {

        System.out.println("\nSelect Input Type:");
        System.out.println("1. Single Word");
        System.out.println("2. Full Line");
        System.out.println("3. File Input");
        System.out.print("Enter choice: ");

        int type = sc.nextInt();
        sc.nextLine();

        String data = "";

        try {
            if (type == 1) {
                System.out.print("Enter word: ");
                data = sc.next();
                sc.nextLine();
            }

            else if (type == 2) {
                System.out.print("Enter line: ");
                data = sc.nextLine();
            }

            else if (type == 3) {
                System.out.print("Enter file path: ");
                String path = sc.nextLine();

                File file = new File(path);
                Scanner fileReader = new Scanner(file);

                while (fileReader.hasNextLine()) {
                    data += fileReader.nextLine() + "\n";
                }

                fileReader.close();
            }

            else {
                System.out.println("Invalid input type!");
            }

        } catch (Exception e) {
            System.out.println("Error reading file!");
        }

        return data;
    }

    // ===================== VALIDATION FUNCTION =====================
    public static boolean validate(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("Invalid input! Cannot be empty.");
            return false;
        }
        return true;
    }

    // ===================== MD5 HASH FUNCTION =====================
    public static String md5Hash(String inputstring) {

        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(inputstring.getBytes());
            byte[] digest = md.digest();

            StringBuilder hexString = new StringBuilder();

            for (byte b : digest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1)
                    hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ===================== COMPARE FUNCTION =====================
    /*
     Compares two inputs and their hashes
    */
    public static void compareInputs(Scanner sc) {

        System.out.println("\n--- Input 1 ---");
        String input1 = inputData(sc);

        System.out.println("\n--- Input 2 ---");
        String input2 = inputData(sc);

        if (validate(input1) && validate(input2)) {

            String hash1 = md5Hash(input1);
            String hash2 = md5Hash(input2);

            System.out.println("\nHash 1: " + hash1);
            System.out.println("Hash 2: " + hash2);

            // Check equality
            if (hash1.equals(hash2)) {
                System.out.println("Result: SAME HASH (Same Content)");
            } else {
                System.out.println("Result: DIFFERENT HASH (Content Changed)");
            }
        }
    }

    // ===================== MAIN FUNCTION =====================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            // ===== MENU =====
            System.out.println("\n===== MD5 MENU =====");
            System.out.println("1. Generate Hash");
            System.out.println("2. Compare Two Inputs");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            // OPTION 1
            if (choice == 1) {

                String input = inputData(sc);

                if (validate(input)) {

                    String hash = md5Hash(input);

                    System.out.println("\nHash of input:");
                    System.out.println(hash);
                }
            }

            // OPTION 2
            else if (choice == 2) {
                compareInputs(sc);
            }

            // EXIT
            else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}