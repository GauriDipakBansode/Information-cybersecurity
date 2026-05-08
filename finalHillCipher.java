import java.util.*; // Import Scanner and utilities

public class finalHillCipher {

    // Function to ensure values are always between 0–25
    static int mod(int x) {
        return (x % 26 + 26) % 26; // Handles negative values also
    }

    // Function to find GCD (used for validation)
    static int gcd(int a, int b) {
        if (b == 0) return a; // Base case
        return gcd(b, a % b); // Recursive call
    }

    // Function to find modular inverse of determinant
    static int modInverse(int det) {
        det = mod(det); // Normalize determinant

        for (int i = 1; i < 26; i++) { // Try all values from 1 to 25
            if ((det * i) % 26 == 1) // Check inverse condition
                return i; // Return inverse if found
        }

        return -1; // If inverse not possible
    }

    // Function to take matrix input
    static int[][] inputMatrix(Scanner sc, int n) {

        int[][] matrix = new int[n][n]; // Create n x n matrix

        System.out.println("Enter key matrix values (0–25):");

        for (int i = 0; i < n; i++) { // Loop rows
            for (int j = 0; j < n; j++) { // Loop columns
                matrix[i][j] = sc.nextInt(); // Take input
            }
        }

        return matrix; // Return matrix
    }

    // Function to calculate determinant
    static int determinant(int[][] m, int n) {

        if (n == 2) { // 2x2 matrix
            return m[0][0]*m[1][1] - m[0][1]*m[1][0]; // ad - bc
        }

        // 3x3 determinant formula
        return m[0][0]*(m[1][1]*m[2][2] - m[1][2]*m[2][1])
             - m[0][1]*(m[1][0]*m[2][2] - m[1][2]*m[2][0])
             + m[0][2]*(m[1][0]*m[2][1] - m[1][1]*m[2][0]);
    }

    // Function to calculate adjoint (needed for inverse)
    static void adjoint(int[][] m, int[][] adj) {

        // Each element is cofactor of matrix

        adj[0][0] =  (m[1][1]*m[2][2] - m[1][2]*m[2][1]);
        adj[0][1] = -(m[1][0]*m[2][2] - m[1][2]*m[2][0]);
        adj[0][2] =  (m[1][0]*m[2][1] - m[1][1]*m[2][0]);

        adj[1][0] = -(m[0][1]*m[2][2] - m[0][2]*m[2][1]);
        adj[1][1] =  (m[0][0]*m[2][2] - m[0][2]*m[2][0]);
        adj[1][2] = -(m[0][0]*m[2][1] - m[0][1]*m[2][0]);

        adj[2][0] =  (m[0][1]*m[1][2] - m[0][2]*m[1][1]);
        adj[2][1] = -(m[0][0]*m[1][2] - m[0][2]*m[1][0]);
        adj[2][2] =  (m[0][0]*m[1][1] - m[0][1]*m[1][0]);
    }

    // Function to compute inverse matrix
    static boolean inverse(int[][] m, int[][] inv, int n) {

        int det = determinant(m, n); // Calculate determinant
        det = mod(det); // Normalize

        if (gcd(det, 26) != 1) { // Check invertibility condition
            System.out.println("Matrix not invertible!");
            return false;
        }

        int invDet = modInverse(det); // Find modular inverse

        if (n == 2) { // For 2x2 matrix

            // Swap diagonal elements
            inv[0][0] = m[1][1];
            inv[1][1] = m[0][0];

            // Change sign of off-diagonal
            inv[0][1] = -m[0][1];
            inv[1][0] = -m[1][0];

            // Multiply with inverse determinant
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    inv[i][j] = mod(inv[i][j] * invDet);
                }
            }
        }

        else { // For 3x3 matrix

            int[][] adj = new int[3][3]; // Create adjoint matrix
            adjoint(m, adj); // Compute adjoint

            // Multiply adjoint with inverse determinant
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    inv[i][j] = mod(adj[i][j] * invDet);
                }
            }
        }

        return true; // Inverse computed
    }

    // Function to perform encryption/decryption
    static String process(String text, int[][] key, int n) {

        // Padding if length not multiple of n
        while (text.length() % n != 0) {
            text += "X"; // Add padding
        }

        String result = ""; // Store output

        // Process in blocks of size n
        for (int i = 0; i < text.length(); i += n) {

            for (int row = 0; row < n; row++) {

                int sum = 0; // Initialize sum

                for (int col = 0; col < n; col++) {

                    int val = text.charAt(i + col) - 'A'; // Convert char to number

                    sum += key[row][col] * val; // Multiply and add
                }

                result += (char)(mod(sum) + 'A'); // Convert back to char
            }
        }

        return result; // Return result
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Scanner object

        System.out.print("Enter matrix size (2 or 3): ");
        int n = sc.nextInt(); // Read size

        int[][] key = inputMatrix(sc, n); // Input key matrix

        int det = mod(determinant(key, n)); // Compute determinant
        System.out.println("Determinant: " + det);

        int[][] inv = new int[n][n]; // Create inverse matrix

        if (!inverse(key, inv, n)) return; // Stop if not invertible

        System.out.println("Inverse Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(inv[i][j] + " "); // Print values
            }
            System.out.println();
        }

        sc.nextLine(); // Clear buffer

        System.out.print("Enter plaintext (CAPITAL only): ");
        String text = sc.nextLine().toUpperCase(); // Read input

        if (!text.matches("[A-Z]+")) { // Validate input
            System.out.println("Invalid input!");
            return;
        }

        String cipher = process(text, key, n); // Encrypt
        System.out.println("Encrypted: " + cipher);

        String decrypted = process(cipher, inv, n); // Decrypt
        System.out.println("Decrypted: " + decrypted);

        sc.close(); // Close scanner
    }
}