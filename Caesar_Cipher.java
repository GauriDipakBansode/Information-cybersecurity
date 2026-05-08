import java.io.File;
import java.util.*;  // Importing Scanner and other utility classes

// Class definition
public class Caesar_Cipher {

    // Function to perform Caesar Cipher encryption
    public static String fun(String s, int key) {

        int n = s.length();   // Store length of input string
        String str = "";      // Empty string to store encrypted result

        // Loop through each character of the string
        for(int i = 0; i < n; i++) {

            char ch = s.charAt(i);  // Get character at index i

            // Check if character is uppercase (A-Z)
            if(Character.isUpperCase(ch)) {

                /*
                 Formula explanation:
                 Step 1: Convert character to 0–25 range → (ch - 65)
                 Step 2: Add key (shift)
                 Step 3: Take modulo 26 (wrap around alphabet)
                 Step 4: Convert back to ASCII by adding 65
                */
                ch = (char)(((int)(ch) + key - 65) % 26 + 65);

                str += ch;  // Append encrypted character to result string

            } else {

                /*
                 If character is lowercase (a-z)

                 Same logic as uppercase but:
                 - 'a' ASCII value = 97
                 - So we subtract 97 and add 97 back
                */
                ch = (char)(((int)(ch) + key - 97) % 26 + 97);

                str += ch;  // Append encrypted character
            }
        }

        return str;  // Return final encrypted string
    }

    // Main method (entry point of program)
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {   // Loop for menu

            // Menu options
            System.out.println("\n===== Caesar Cipher Menu =====");
            System.out.println("1. String Input");
            System.out.println("2. File Input");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            // OPTION 1: STRING INPUT
            if (choice == 1) {

                System.out.print("Enter string: ");
                String s = sc.nextLine();

                System.out.print("Enter key: ");
                int key = sc.nextInt();

                String result = fun(s, key);

                System.out.println("Encrypted Text: " + result);
            }

            // OPTION 2: FILE INPUT
            else if (choice == 2) {

                try {
                    System.out.print("Enter file path: ");
                    String path = sc.nextLine();

                    System.out.print("Enter key: ");
                    int key = sc.nextInt();
                    sc.nextLine();

                    File file = new File(path);
                    Scanner fileReader = new Scanner(file);

                    String content = "";

                    // Read full file
                    while (fileReader.hasNextLine()) {
                        content += fileReader.nextLine() + "\n";
                    }

                    fileReader.close();

                    // Encrypt file content
                    String result = fun(content, key);

                    System.out.println("\nEncrypted File Content:\n");
                    System.out.println(result);

                } catch (Exception e) {
                    System.out.println("Error reading file!");
                }
            }

            // OPTION 3: EXIT
            else if (choice == 3) {
                System.out.println("Exiting program...");
                break;
            }

            // INVALID CHOICE
            else {
                System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}


    