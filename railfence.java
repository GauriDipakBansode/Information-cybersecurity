// Java program to illustrate Rail Fence Cipher
// Includes both Encryption and Decryption

import java.util.Arrays;

class RailFence {

    // ================= ENCRYPTION =================
    public static String encryptRailFence(String text, int key) {

        /*
         Create matrix:
         rows = key (number of rails)
         columns = length of text
        */
        char[][] rail = new char[key][text.length()];

        // Fill matrix with '\n' to mark empty spaces
        for (int i = 0; i < key; i++)
            Arrays.fill(rail[i], '\n');

        boolean dirDown = false; // Direction flag
        int row = 0, col = 0;

        // Traverse the text
        for (int i = 0; i < text.length(); i++) {

            /*
             If we are at first or last row,
             reverse direction
            */
            if (row == 0 || row == key - 1)
                dirDown = !dirDown;

            // Place character in matrix
            rail[row][col++] = text.charAt(i);

            // Move to next row depending on direction
            if (dirDown)
                row++;
            else
                row--;
        }

        /*
         Read matrix row-wise to get cipher text
        */
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < key; i++)
            for (int j = 0; j < text.length(); j++)
                if (rail[i][j] != '\n')
                    result.append(rail[i][j]);

        return result.toString();
    }

    // ================= DECRYPTION =================
    public static String decryptRailFence(String cipher, int key) {

        // Create matrix same as encryption
        char[][] rail = new char[key][cipher.length()];

        // Fill with '\n'
        for (int i = 0; i < key; i++)
            Arrays.fill(rail[i], '\n');

        boolean dirDown = true;
        int row = 0, col = 0;

        /*
         Step 1: Mark zig-zag pattern using '*'
        */
        for (int i = 0; i < cipher.length(); i++) {

            if (row == 0)
                dirDown = true;
            if (row == key - 1)
                dirDown = false;

            rail[row][col++] = '*';

            if (dirDown)
                row++;
            else
                row--;
        }

        /*
         Step 2: Fill marked positions with cipher text
        */
        int index = 0;
        for (int i = 0; i < key; i++)
            for (int j = 0; j < cipher.length(); j++)
                if (rail[i][j] == '*' && index < cipher.length())
                    rail[i][j] = cipher.charAt(index++);

        /*
         Step 3: Read matrix in zig-zag manner
        */
        StringBuilder result = new StringBuilder();

        row = 0;
        col = 0;

        for (int i = 0; i < cipher.length(); i++) {

            if (row == 0)
                dirDown = true;
            if (row == key - 1)
                dirDown = false;

            // Append character
            result.append(rail[row][col++]);

            // Move direction
            if (dirDown)
                row++;
            else
                row--;
        }

        return result.toString();
    }

    // ================= MAIN FUNCTION =================
    public static void main(String[] args) {

        // Encryption examples
        System.out.println("Encrypted Message: ");
        System.out.println(encryptRailFence("attack at once", 2));
        System.out.println(encryptRailFence("GeeksforGeeks ", 3));
        System.out.println(encryptRailFence("defend the east wall", 3));

        // Decryption examples
        System.out.println("\nDecrypted Message: ");
        System.out.println(decryptRailFence("atc toctaka ne", 2));
        System.out.println(decryptRailFence("GsGsekfrek eoe", 3));
        System.out.println(decryptRailFence("dnhaweedtees alf  tl", 3));
    }
}