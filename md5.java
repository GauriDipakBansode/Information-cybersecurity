// Importing required libraries for hashing
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

// Class name (should ideally start with capital letter → Md5)
public class md5 {

    public static void main(String[] args) {

        // Step 1: Define input message (data to hash)
        String inputstring = "This is a message sent by a computer user.";

        try {
            /*
             Step 2: Create MessageDigest object
             "MD5" specifies the hashing algorithm
            */
            MessageDigest md = MessageDigest.getInstance("MD5");

            /*
             Step 3: Convert input string into bytes
             and update the digest
            */
            md.update(inputstring.getBytes());

            /*
             Step 4: Perform hashing
             digest() returns byte array (raw hash)
            */
            byte[] digest = md.digest();

            // Step 5: Print heading
            System.out.println("Hash of the input string:");

            /*
             Step 6: Convert byte array into hexadecimal format
             (because raw bytes are not human-readable)
            */
            StringBuilder hexString = new StringBuilder();

            for (byte b : digest) {

                /*
                 Convert each byte to hex:
                 0xff & b ensures unsigned value (0–255)
                */
                String hex = Integer.toHexString(0xff & b);

                /*
                 If hex value is single digit (like 'a'),
                 prepend '0' → '0a' to maintain consistency
                */
                if (hex.length() == 1)
                    hexString.append('0');

                // Append hex value to final string
                hexString.append(hex);
            }

            // Step 7: Print final hash value
            System.out.println(hexString.toString());

        } catch (NoSuchAlgorithmException e) {

            /*
             Exception handling:
             If MD5 algorithm is not found (rare case)
            */
            e.printStackTrace();
        }
    }
}