// Java code to implement Hill Cipher (2x2)
class HillCipher2cross2 {

    // Function to generate 2x2 key matrix from key string
    static void getKeyMatrix(String key, int keyMatrix[][]) {
        int k = 0;

        // Fill 2x2 matrix using key characters
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                /*
                 Convert character to number:
                 A -> 0, B -> 1, ..., Z -> 25
                 ASCII of 'A' = 65
                 So (char % 65) gives range 0–25
                */
                keyMatrix[i][j] = (key.charAt(k)) % 65;
                k++;
            }
        }
    }

    // Function to encrypt message using matrix multiplication
    static void encrypt(int cipherMatrix[][],
                        int keyMatrix[][],
                        int messageVector[][]) {

        int i, j, x;

        // Perform matrix multiplication: (2x2) * (2x1) = (2x1)
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 1; j++) {

                cipherMatrix[i][j] = 0; // Initialize value

                for (x = 0; x < 2; x++) {

                    /*
                     Matrix multiplication step:
                     cipher[i][j] += key[i][x] * message[x][j]
                    */
                    cipherMatrix[i][j] +=
                        keyMatrix[i][x] * messageVector[x][j];
                }

                /*
                 Apply modulo 26 to keep values within alphabet range
                 (since we only have 26 letters)
                */
                cipherMatrix[i][j] = cipherMatrix[i][j] % 26;
            }
        }
    }

    // Main Hill Cipher function
    static void HillCipher(String message, String key) {

        // Step 1: Create key matrix
        int[][] keyMatrix = new int[2][2];
        getKeyMatrix(key, keyMatrix);

        // Step 2: Create message vector (2x1)
        int[][] messageVector = new int[2][1];

        for (int i = 0; i < 2; i++) {

            /*
             Convert message characters to numbers:
             A -> 0, B -> 1, ..., Z -> 25
            */
            messageVector[i][0] = (message.charAt(i)) % 65;
        }

        // Step 3: Create cipher matrix (2x1)
        int[][] cipherMatrix = new int[2][1];

        // Step 4: Encrypt using matrix multiplication
        encrypt(cipherMatrix, keyMatrix, messageVector);

        // Step 5: Convert result back to characters
        String CipherText = "";

        for (int i = 0; i < 2; i++) {

            /*
             Convert number back to character:
             0 -> A, 1 -> B, ..., 25 -> Z
            */
            CipherText += (char)(cipherMatrix[i][0] + 65);
        }

        // Step 6: Print encrypted text
        System.out.println("Ciphertext: " + CipherText);
    }

    // Driver code
    public static void main(String[] args) {

        // Message must be 2 characters for 2x2 matrix
        String message = "HI";

        // Key must be 4 characters (2x2 matrix)
        String key = "HILL";

        /*
         Key Matrix formed:
         H I
         L L
        */

        HillCipher(message, key);
    }
}