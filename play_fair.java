import java.util.*;
import java.io.*;

class play_fair {

    // ===================== INPUT FUNCTION =====================
    static StringBuilder inputData(Scanner sc) {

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
                Scanner fr = new Scanner(file);

                while (fr.hasNextLine()) {
                    data += fr.nextLine() + "\n";
                }

                fr.close();
            }

            else {
                System.out.println("Invalid choice!");
            }

        } catch (Exception e) {
            System.out.println("File error!");
        }

        return new StringBuilder(data);
    }

    // ===================== VALIDATION =====================
    static boolean validate(StringBuilder str) {

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!Character.isLetter(ch) && ch != ' ') {
                System.out.println("Invalid input! Only alphabets allowed.");
                return false;
            }
        }

        return true;
    }

    // ===================== LOWERCASE =====================
    static void toLowerCase(StringBuilder plain) {

        for (int i = 0; i < plain.length(); i++) {

            if (plain.charAt(i) >= 'A' && plain.charAt(i) <= 'Z')
                plain.setCharAt(i, (char)(plain.charAt(i) + 32));
        }
    }

    // ===================== REMOVE SPACES =====================
    static void removeSpaces(StringBuilder plain) {

        StringBuilder temp = new StringBuilder();

        for (int i = 0; i < plain.length(); i++) {
            if (plain.charAt(i) != ' ') {
                temp.append(plain.charAt(i));
            }
        }

        plain.setLength(0);
        plain.append(temp);
    }

    // ===================== HANDLE DUPLICATES =====================
    static void handleDuplicates(StringBuilder str) {

        for (int i = 0; i < str.length() - 1; i += 2) {

            if (str.charAt(i) == str.charAt(i + 1)) {
                str.insert(i + 1, 'x');
            }
        }
    }

    // ===================== MAKE EVEN =====================
    static void prepare(StringBuilder str) {

        if (str.length() % 2 != 0) {
            str.append('x');
        }
    }

    // ===================== KEY MATRIX =====================
    static void generateKeyTable(StringBuilder key, char[][] keyT) {

        int[] hash = new int[26];

        for (int i = 0; i < key.length(); i++) {
            if (key.charAt(i) != 'j')
                hash[key.charAt(i) - 'a'] = 2;
        }

        hash['j' - 'a'] = 1;

        int i = 0, j = 0;

        for (int k = 0; k < key.length(); k++) {

            if (hash[key.charAt(k) - 'a'] == 2) {

                hash[key.charAt(k) - 'a']--;

                keyT[i][j++] = key.charAt(k);

                if (j == 5) {
                    i++;
                    j = 0;
                }
            }
        }

        for (int k = 0; k < 26; k++) {

            if (hash[k] == 0) {

                keyT[i][j++] = (char)(k + 'a');

                if (j == 5) {
                    i++;
                    j = 0;
                }
            }
        }
    }

    // ===================== SEARCH =====================
    static void search(char[][] keyT, char a, char b, int[] arr) {

        if (a == 'j') a = 'i';
        if (b == 'j') b = 'i';

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                if (keyT[i][j] == a) {
                    arr[0] = i;
                    arr[1] = j;
                }

                else if (keyT[i][j] == b) {
                    arr[2] = i;
                    arr[3] = j;
                }
            }
        }
    }

    // ===================== ENCRYPT =====================
    static void encrypt(StringBuilder str, char[][] keyT) {

        int[] arr = new int[4];

        for (int i = 0; i < str.length(); i += 2) {

            search(keyT, str.charAt(i), str.charAt(i + 1), arr);

            if (arr[0] == arr[2]) {
                str.setCharAt(i, keyT[arr[0]][(arr[1] + 1) % 5]);
                str.setCharAt(i + 1, keyT[arr[0]][(arr[3] + 1) % 5]);
            }

            else if (arr[1] == arr[3]) {
                str.setCharAt(i, keyT[(arr[0] + 1) % 5][arr[1]]);
                str.setCharAt(i + 1, keyT[(arr[2] + 1) % 5][arr[1]]);
            }

            else {
                str.setCharAt(i, keyT[arr[0]][arr[3]]);
                str.setCharAt(i + 1, keyT[arr[2]][arr[1]]);
            }
        }
    }

    // ===================== DECRYPT =====================
    static void decrypt(StringBuilder str, char[][] keyT) {

        int[] arr = new int[4];

        for (int i = 0; i < str.length(); i += 2) {

            search(keyT, str.charAt(i), str.charAt(i + 1), arr);

            if (arr[0] == arr[2]) {
                str.setCharAt(i, keyT[arr[0]][(arr[1] + 4) % 5]);
                str.setCharAt(i + 1, keyT[arr[0]][(arr[3] + 4) % 5]);
            }

            else if (arr[1] == arr[3]) {
                str.setCharAt(i, keyT[(arr[0] + 4) % 5][arr[1]]);
                str.setCharAt(i + 1, keyT[(arr[2] + 4) % 5][arr[1]]);
            }

            else {
                str.setCharAt(i, keyT[arr[0]][arr[3]]);
                str.setCharAt(i + 1, keyT[arr[2]][arr[1]]);
            }
        }
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== PLAYFAIR MENU =====");
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 3) break;

            System.out.print("Enter Key: ");
            StringBuilder key = new StringBuilder(sc.nextLine());

            StringBuilder text = inputData(sc);

            if (!validate(key) || !validate(text)) continue;

            toLowerCase(key);
            removeSpaces(key);

            toLowerCase(text);
            removeSpaces(text);

            handleDuplicates(text);
            prepare(text);

            char[][] keyT = new char[5][5];
            generateKeyTable(key, keyT);

            if (choice == 1) {

                encrypt(text, keyT);
                System.out.println("Encrypted: " + text);
            }

            else if (choice == 2) {

                decrypt(text, keyT);
                System.out.println("Decrypted: " + text);
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}