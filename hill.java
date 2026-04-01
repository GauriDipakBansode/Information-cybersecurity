// Java code to implement Hill Cipher (3x3)
class GFG 
{

// Function to generate the key matrix (3x3) from the key string
static void getKeyMatrix(String key, int keyMatrix[][])
{
    int k = 0; // Index to traverse key string

    // Fill 3x3 matrix using key characters
    for (int i = 0; i < 3; i++) 
    {
        for (int j = 0; j < 3; j++) 
        {
            /*
             Convert character to number:
             A -> 0, B -> 1, ..., Z -> 25
             ASCII value of 'A' = 65
             So (char % 65) gives range 0–25
            */
            keyMatrix[i][j] = (key.charAt(k)) % 65;
            k++; // Move to next character in key
        }
    }
}

// Function to encrypt the message using matrix multiplication
static void encrypt(int cipherMatrix[][],
            int keyMatrix[][], 
            int messageVector[][])
{
    int x, i, j;

    // Multiply keyMatrix (3x3) with messageVector (3x1)
    for (i = 0; i < 3; i++) 
    {
        for (j = 0; j < 1; j++)
        {
            cipherMatrix[i][j] = 0; // Initialize value

            for (x = 0; x < 3; x++)
            {
                /*
                 Matrix multiplication step:
                 cipher[i][j] += key[i][x] * message[x][j]
                */
                cipherMatrix[i][j] += 
                    keyMatrix[i][x] * messageVector[x][j];
            }

            /*
             Apply modulo 26 to keep values within A-Z range
            */
            cipherMatrix[i][j] = cipherMatrix[i][j] % 26;
        }
    }
}

// Main function to perform Hill Cipher encryption
static void HillCipher(String message, String key)
{
    // Step 1: Create key matrix (3x3)
    int [][]keyMatrix = new int[3][3];
    getKeyMatrix(key, keyMatrix);

    // Step 2: Create message vector (3x1)
    int [][]messageVector = new int[3][1];

    // Convert message characters to numbers
    for (int i = 0; i < 3; i++)
    {
        /*
         A -> 0, B -> 1, ..., Z -> 25
        */
        messageVector[i][0] = (message.charAt(i)) % 65;
    }

    // Step 3: Create cipher matrix (3x1)
    int [][]cipherMatrix = new int[3][1];

    // Step 4: Encrypt using matrix multiplication
    encrypt(cipherMatrix, keyMatrix, messageVector);

    // Step 5: Convert encrypted numbers back to characters
    String CipherText = "";

    for (int i = 0; i < 3; i++)
    {
        /*
         Convert number back to character:
         0 -> A, 1 -> B, ..., 25 -> Z
        */
        CipherText += (char)(cipherMatrix[i][0] + 65);
    }

    // Step 6: Print final encrypted text
    System.out.print("Ciphertext: " + CipherText);
}

// Driver code (main method)
public static void main(String[] args) 
{
    // Message must be exactly 3 characters
    String message = "ACT";

    // Key must be exactly 9 characters (3x3 matrix)
    String key = "GYBNQKURP";

    /*
     Key Matrix formed:
     G  Y  B
     N  Q  K
     U  R  P
    */

    // Call Hill Cipher function
    HillCipher(message, key);
}
}