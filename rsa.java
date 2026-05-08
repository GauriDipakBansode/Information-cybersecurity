// Import BigInteger class for handling large numbers
import java.math.BigInteger;

class rsa {

    // Function to compute (base^expo) mod m
    // This is efficient modular exponentiation
    static BigInteger power(BigInteger base, BigInteger expo, BigInteger m) {
        return base.modPow(expo, m); // Built-in method
    }

    // Function to find modular inverse of e modulo phi(n)
    // Finds d such that: (e * d) % phi(n) = 1
    static BigInteger modInverse(BigInteger e, BigInteger phi) {
        return e.modInverse(phi); // Built-in method
    }

    // ================= KEY GENERATION =================
    static void generateKeys(BigInteger[] keys) {

        /*
         Step 1: Choose two large prime numbers
        */
        BigInteger p = new BigInteger("7919");
        BigInteger q = new BigInteger("1009");

        /*
         Step 2: Compute n = p * q
         n is used in both public and private keys
        */
        BigInteger n = p.multiply(q);

        /*
         Step 3: Compute Euler’s Totient Function
         phi(n) = (p-1)(q-1)
        */
        BigInteger phi = p.subtract(BigInteger.ONE)
                          .multiply(q.subtract(BigInteger.ONE));

        /*
         Step 4: Choose e such that:
         1 < e < phi(n)
         gcd(e, phi(n)) = 1
        */
        BigInteger e = BigInteger.ZERO;

        for (e = new BigInteger("2");
             e.compareTo(phi) < 0;
             e = e.add(BigInteger.ONE)) {

            // Check if e and phi are coprime
            if (e.gcd(phi).equals(BigInteger.ONE)) {
                break;
            } 
        }

        /*
         Step 5: Compute d (private key)
         d is modular inverse of e
         (e * d) % phi(n) = 1
        */
        BigInteger d = modInverse(e, phi);

        /*
         Store keys:
         keys[0] = e (public key)
         keys[1] = d (private key)
         keys[2] = n (common modulus)
        */
        keys[0] = e;
        keys[1] = d;
        keys[2] = n;
    }

    // ================= ENCRYPTION =================
    static BigInteger encrypt(BigInteger m, BigInteger e, BigInteger n) {

        /*
         Encryption formula:
         C = (M^e) mod n
        */
        return power(m, e, n);
    }

    // ================= DECRYPTION =================
    static BigInteger decrypt(BigInteger c, BigInteger d, BigInteger n) {

        /*
         Decryption formula:
         M = (C^d) mod n
        */
        return power(c, d, n);
    }

    // ================= MAIN FUNCTION =================
    public static void main(String[] args) {

        BigInteger[] keys = new BigInteger[3]; // e, d, n

        // Step 1: Generate keys
        generateKeys(keys);

        // Display public and private keys
        System.out.println("Public Key (e, n): (" + keys[0] + ", " + keys[2] + ")");
        System.out.println("Private Key (d, n): (" + keys[1] + ", " + keys[2] + ")");

        // Step 2: Define message (must be < n)
        BigInteger M = new BigInteger("123");
        System.out.println("Original Message: " + M);

        // Step 3: Encrypt message
        BigInteger C = encrypt(M, keys[0], keys[2]);
        System.out.println("Encrypted Message: " + C);

        // Step 4: Decrypt message
        BigInteger decrypted = decrypt(C, keys[1], keys[2]);
        System.out.println("Decrypted Message: " + decrypted);
    }
}