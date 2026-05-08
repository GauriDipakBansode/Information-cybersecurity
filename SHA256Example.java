import java.security.MessageDigest;

public class SHA256Example {

    public static String getSHA256(String input) {
        try {
            // Create MessageDigest object for SHA-256
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            // Convert input string to bytes and compute hash
            byte[] hash = md.digest(input.getBytes());

            // Convert byte array to hexadecimal string
            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);

                if (hex.length() == 1) {
                    hexString.append('0');
                }

                hexString.append(hex);
            }

            return hexString.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        String input = "hello";

        String hash = getSHA256(input);

        System.out.println("Input: " + input);
        System.out.println("SHA-256 Hash: " + hash);
    }
}