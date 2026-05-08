import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Scanner;

public class AES_Menu {

    // ================= COMMON ENCRYPT =================
    public static byte[] encrypt(String data, SecretKey key, String transformation, byte[] iv) throws Exception {
        Cipher cipher = Cipher.getInstance(transformation);

        if (iv != null)
            cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
        else
            cipher.init(Cipher.ENCRYPT_MODE, key);

        return cipher.doFinal(data.getBytes());
    }

    // ================= COMMON DECRYPT =================
    public static String decrypt(byte[] encrypted, SecretKey key, String transformation, byte[] iv) throws Exception {
        Cipher cipher = Cipher.getInstance(transformation);

        if (iv != null)
            cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
        else
            cipher.init(Cipher.DECRYPT_MODE, key);

        return new String(cipher.doFinal(encrypted));
    }

    // ================= ECB =================
    public static void ECB(String msg, SecretKey key) throws Exception {

        // ECB → fixed 16-byte blocks → needs padding
        String transformation = "AES/ECB/PKCS5Padding";

        byte[] enc = encrypt(msg, key, transformation, null);
        String encStr = Base64.getEncoder().encodeToString(enc);

        String dec = decrypt(Base64.getDecoder().decode(encStr), key, transformation, null);

        System.out.println("\n[ECB]");
        System.out.println("Encrypted: " + encStr);
        System.out.println("Decrypted: " + dec);
    }

    // ================= CBC =================
    public static void CBC(String msg, SecretKey key) throws Exception {

        // CBC → block-based → needs padding
        String transformation = "AES/CBC/PKCS5Padding";

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        byte[] enc = encrypt(msg, key, transformation, iv);
        String encStr = Base64.getEncoder().encodeToString(enc);

        String dec = decrypt(Base64.getDecoder().decode(encStr), key, transformation, iv);

        System.out.println("\n[CBC]");
        System.out.println("Encrypted: " + encStr);
        System.out.println("Decrypted: " + dec);
    }

    // ================= CFB =================
    public static void CFB(String msg, SecretKey key) throws Exception {

        // CFB → stream-like → NO padding needed
        String transformation = "AES/CFB/NoPadding";

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        byte[] enc = encrypt(msg, key, transformation, iv);
        String encStr = Base64.getEncoder().encodeToString(enc);

        String dec = decrypt(Base64.getDecoder().decode(encStr), key, transformation, iv);

        System.out.println("\n[CFB]");
        System.out.println("Encrypted: " + encStr);
        System.out.println("Decrypted: " + dec);
    }

    // ================= OFB =================
    public static void OFB(String msg, SecretKey key) throws Exception {

        // OFB → stream-like → NO padding needed
        String transformation = "AES/OFB/NoPadding";

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        byte[] enc = encrypt(msg, key, transformation, iv);
        String encStr = Base64.getEncoder().encodeToString(enc);

        String dec = decrypt(Base64.getDecoder().decode(encStr), key, transformation, iv);

        System.out.println("\n[OFB]");
        System.out.println("Encrypted: " + encStr);
        System.out.println("Decrypted: " + dec);
    }

    // ================= CTR =================
    public static void CTR(String msg, SecretKey key) throws Exception {

        // CTR → counter-based → stream-like → NO padding needed
        String transformation = "AES/CTR/NoPadding";

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        byte[] enc = encrypt(msg, key, transformation, iv);
        String encStr = Base64.getEncoder().encodeToString(enc);

        String dec = decrypt(Base64.getDecoder().decode(encStr), key, transformation, iv);

        System.out.println("\n[CTR]");
        System.out.println("Encrypted: " + encStr);
        System.out.println("Decrypted: " + dec);
    }

    // ================= MAIN MENU =================
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        // Generate AES Key once
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        SecretKey key = keyGen.generateKey();

        while (true) {

            System.out.println("\n===== AES MENU =====");
            System.out.println("1. ECB");
            System.out.println("2. CBC");
            System.out.println("3. CFB");
            System.out.println("4. OFB");
            System.out.println("5. CTR");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 6) {
                System.out.println("Exiting...");
                break;
            }

            System.out.print("Enter message: ");
            String msg = sc.nextLine();

            switch (choice) {

                case 1: ECB(msg, key); break;
                case 2: CBC(msg, key); break;
                case 3: CFB(msg, key); break;
                case 4: OFB(msg, key); break;
                case 5: CTR(msg, key); break;

                default: System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}