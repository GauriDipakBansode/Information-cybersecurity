import java.util.*;

// Class definition
class GfG {

    // Function to convert uppercase letters to lowercase
    static void toLowerCase(StringBuilder plain) {
        for (int i = 0; i < plain.length(); i++) {

            /*
             ASCII:
             A–Z → 65–90
             a–z → 97–122

             Adding 32 converts uppercase → lowercase
            */
            if (plain.charAt(i) > 64 && plain.charAt(i) < 91)
                plain.setCharAt(i, (char)(plain.charAt(i) + 32));
        }
    }

    // Function to remove spaces from string
    static void removeSpaces(StringBuilder plain) {
        StringBuilder temp = new StringBuilder();

        for (int i = 0; i < plain.length(); i++) {

            // Skip spaces and store only characters
            if (plain.charAt(i) != ' ') {
                temp.append(plain.charAt(i));
            }
        }

        // Replace original string with new string without spaces
        plain.setLength(0);
        plain.append(temp);
    }

    // Function to generate 5x5 key matrix
    static void generateKeyTable(StringBuilder key, char[][] keyT) {

        int n = key.length();

        /*
         Hash array to track characters:
         0 → not used
         1 → skip (for 'j')
         2 → present in key
        */
        int[] hash = new int[26];

        // Mark characters present in key
        for (int i = 0; i < n; i++) {
            if (key.charAt(i) != 'j')
                hash[key.charAt(i) - 97] = 2;
        }

        // 'j' is merged with 'i' in Playfair
        hash['j' - 97] = 1;

        int i = 0, j = 0;

        // Fill matrix with key characters first
        for (int k = 0; k < n; k++) {

            if (hash[key.charAt(k) - 97] == 2) {

                hash[key.charAt(k) - 97] -= 1;

                keyT[i][j++] = key.charAt(k);

                // Move to next row after 5 columns
                if (j == 5) {
                    i++;
                    j = 0;
                }
            }
        }

        // Fill remaining characters (a–z except j)
        for (int k = 0; k < 26; k++) {

            if (hash[k] == 0) {

                keyT[i][j++] = (char)(k + 97);

                if (j == 5) {
                    i++;
                    j = 0;
                }
            }
        }
    }

    // Function to find position of two characters in matrix
    static void search(char[][] keyT, char a, char b, int[] arr) {

        // Replace 'j' with 'i'
        if (a == 'j') a = 'i';
        if (b == 'j') b = 'i';

        // Find positions in matrix
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                if (keyT[i][j] == a) {
                    arr[0] = i; // row of first char
                    arr[1] = j; // column of first char
                }
                else if (keyT[i][j] == b) {
                    arr[2] = i; // row of second char
                    arr[3] = j; // column of second char
                }
            }
        }
    }

    // Function to make text length even
    static int prepare(StringBuilder str) {

        /*
         Playfair works in pairs (digraphs)
         If odd length → add 'z'
        */
        if (str.length() % 2 != 0) {
            str.append('z');
        }

        return str.length();
    }

    // Function to perform encryption
    static void encrypt(StringBuilder str, char[][] keyT) {

        int[] arr = new int[4];

        // Process characters in pairs
        for (int i = 0; i < str.length(); i += 2) {

            // Get positions of both characters
            search(keyT, str.charAt(i), str.charAt(i + 1), arr);

            /*
             CASE 1: Same row → move right
            */
            if (arr[0] == arr[2]) {
                str.setCharAt(i, keyT[arr[0]][(arr[1] + 1) % 5]);
                str.setCharAt(i + 1, keyT[arr[0]][(arr[3] + 1) % 5]);
            }

            /*
             CASE 2: Same column → move down
            */
            else if (arr[1] == arr[3]) {
                str.setCharAt(i, keyT[(arr[0] + 1) % 5][arr[1]]);
                str.setCharAt(i + 1, keyT[(arr[2] + 1) % 5][arr[1]]);
            }

            /*
             CASE 3: Rectangle → swap columns
            */
            else {
                str.setCharAt(i, keyT[arr[0]][arr[3]]);
                str.setCharAt(i + 1, keyT[arr[2]][arr[1]]);
            }
        }
    }

    // Main Playfair encryption function
    static void encryptByPlayfairCipher(
        StringBuilder str, StringBuilder key) {

        char[][] keyT = new char[5][5];

        // Preprocessing steps
        removeSpaces(key);
        toLowerCase(key);

        toLowerCase(str);
        removeSpaces(str);

        prepare(str);

        // Generate key table
        generateKeyTable(key, keyT);

        // Encrypt the text
        encrypt(str, keyT);
    }

    // Driver code
    public static void main(String[] args) {

        StringBuilder key = new StringBuilder("Monarchy");
        StringBuilder str = new StringBuilder("instruments");

        System.out.println("Key text: " + key);
        System.out.println("Plain text: " + str);

        // Call encryption
        encryptByPlayfairCipher(str, key);

        System.out.println("Cipher text: " + str);
    }
}