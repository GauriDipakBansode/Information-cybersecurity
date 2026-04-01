package ICS_Assignments;  // Package name (used to organize classes)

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

        Scanner sc = new Scanner(System.in);  // Create Scanner object for input

        // Ask user to enter string
        System.out.println("Enter string for encryption:: ");

        String s = sc.next();  // Read input string (single word)

        // Ask user to enter key
        System.out.print("Enter key:: ");

        int key = sc.nextInt();  // Read integer key

        System.out.println();

        // Display original input
        System.out.println("Plain text:: " + s);

        // Display key used
        System.out.println("Key:: " + key);

        // Call function and display encrypted result
        System.out.println("Cipher text:: " + fun(s, key));
    }
}