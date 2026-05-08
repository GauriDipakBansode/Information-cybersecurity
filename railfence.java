import java.util.*;

class railfence {

    // ================= ENCRYPTION =================
    public static String encryptRailFence(String text, int key) {

        /*
         Create 2D matrix:
         rows = key (number of rails)
         columns = length of text
        */
        char[][] rail = new char[key][text.length()];

        // Fill matrix with '\n' (marks empty cells)
        for (int i = 0; i < key; i++) {
            Arrays.fill(rail[i], '\n');
        }

        boolean dirDown = false; // Direction flag (down/up)
        int row = 0, col = 0;    // Start from top-left

        // Traverse each character of text
        for (int i = 0; i < text.length(); i++) {

            /*
             If at first row OR last row,
             reverse direction
            */
            if (row == 0 || row == key - 1)
                dirDown = !dirDown;

            // Place character in current position
            rail[row][col++] = text.charAt(i);

            // Move row index based on direction
            if (dirDown)
                row++;   // go down
            else
                row--;   // go up
        }

        /*
         Read matrix row-wise to generate cipher text
        */
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < key; i++) {
            for (int j = 0; j < text.length(); j++) {

                // Ignore empty cells
                if (rail[i][j] != '\n')
                    result.append(rail[i][j]);
            }
        }

        return result.toString();
    }

    // ================= DECRYPTION =================
    public static String decryptRailFence(String cipher, int key) {

        // Create matrix same size as encryption
        char[][] rail = new char[key][cipher.length()];

        // Fill with '\n'
        for (int i = 0; i < key; i++) {
            Arrays.fill(rail[i], '\n');
        }

        boolean dirDown = true;
        int row = 0, col = 0;

        /*
         STEP 1:
         Mark zig-zag path using '*'
        */
        for (int i = 0; i < cipher.length(); i++) {

            if (row == 0)
                dirDown = true;

            if (row == key - 1)
                dirDown = false;

            // Mark path
            rail[row][col++] = '*';

            // Move row
            if (dirDown)
                row++;
            else
                row--;
        }

        /*
         STEP 2:
         Fill '*' positions with cipher characters
        */
        int index = 0;

        for (int i = 0; i < key; i++) {
            for (int j = 0; j < cipher.length(); j++) {

                if (rail[i][j] == '*' && index < cipher.length()) {
                    rail[i][j] = cipher.charAt(index++);
                }
            }
        }

        /*
         STEP 3:
         Read zig-zag pattern to reconstruct plaintext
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

    // ================= VALIDATION =================
    static boolean validate(String text, int key) {

        if (key <= 1) {
            System.out.println("Invalid key! Must be > 1");
            return false;
        }
        if(key == text.length()){
            System.out.println("Invalid key! Must be > 1");
            return false;
        }

        if (text == null || text.isEmpty()) {
            System.out.println("Text cannot be empty!");
            return false;
        }

        return true;
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== RAIL FENCE MENU =====");
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 3) {
                System.out.println("Exiting...");
                break;
            }

            // ===== INPUT TEXT =====
            System.out.print("Enter text: ");
            String text = sc.nextLine();

            // ===== INPUT KEY =====
            System.out.print("Enter key (rails): ");
            int key = sc.nextInt();
            sc.nextLine();

            // ===== VALIDATION =====
            if (!validate(text, key)) continue;

            // ===== ENCRYPT =====
            if (choice == 1) {

                String cipher = encryptRailFence(text, key);
                System.out.println("Encrypted: " + cipher);
            }

            // ===== DECRYPT =====
            else if (choice == 2) {

                String plain = decryptRailFence(text, key);
                System.out.println("Decrypted: " + plain);
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}