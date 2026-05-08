// Import BigInteger for large number handling
import java.math.BigInteger;

class rsaWithoutLibraries {

    // ===================== MANUAL POWER FUNCTION =====================
    /*
     Computes (base^expo) mod m using repeated squaring
     This replaces modPow()
    */
    static BigInteger power(BigInteger base, BigInteger expo, BigInteger m) {

        BigInteger result = BigInteger.ONE;

        base = base.mod(m); // Reduce base initially

        while (expo.compareTo(BigInteger.ZERO) > 0) {

            // If exponent is odd → multiply result
            if (expo.mod(BigInteger.TWO).equals(BigInteger.ONE)) {
                result = (result.multiply(base)).mod(m);
            }

            // Square the base
            base = (base.multiply(base)).mod(m);

            // Divide exponent by 2
            expo = expo.divide(BigInteger.TWO);
        }

        return result;
    }

    // ===================== MANUAL MOD INVERSE =====================
    /*
     Extended Euclidean Algorithm
     Finds d such that (e * d) % phi = 1
     This replaces modInverse()
    */
    static BigInteger modInverse(BigInteger b, BigInteger n) {

        BigInteger q = BigInteger.ZERO;
        BigInteger r = BigInteger.ZERO;

        BigInteger t1 = BigInteger.ZERO;
        BigInteger t2 = BigInteger.ONE;
        BigInteger t3 = BigInteger.ZERO;

        while (b.compareTo(BigInteger.ZERO) > 0) {

            // q = n / b
            q = n.divide(b);

            // r = n % b
            r = n.mod(b);

            // t3 = t1 - q * t2
            t3 = t1.subtract(q.multiply(t2));

            // update t values
            t1 = t2;
            t2 = t3;

            // update n and b
            n = b;
            b = r;
        }

        // If gcd != 1 → inverse not possible
        if (!n.equals(BigInteger.ONE)) {
            return BigInteger.valueOf(-1);
        }

        // Make positive
        if (t1.compareTo(BigInteger.ZERO) < 0) {
            t1 = t1.add(n);
        }

    return t1;
}

    // ===================== KEY GENERATION =====================
    static void generateKeys(BigInteger[] keys) {

        // Step 1: Fixed prime numbers
        BigInteger p = new BigInteger("7919");
        BigInteger q = new BigInteger("1009");

        // Step 2: n = p * q
        BigInteger n = p.multiply(q);

        // Step 3: phi(n)
        BigInteger phi = p.subtract(BigInteger.ONE)
                          .multiply(q.subtract(BigInteger.ONE));

        // Step 4: Find e such that gcd(e, phi) = 1
        BigInteger e;

        for (e = new BigInteger("2");
             e.compareTo(phi) < 0;
             e = e.add(BigInteger.ONE)) {

            if (e.gcd(phi).equals(BigInteger.ONE)) {
                break;
            }
        }

        // Step 5: Find d manually
        BigInteger d = modInverse(e, phi);

        // Store keys
        keys[0] = e;
        keys[1] = d;
        keys[2] = n;
    }

    // ===================== ENCRYPTION =====================
    static BigInteger encrypt(BigInteger m, BigInteger e, BigInteger n) {

        // C = (M^e) mod n
        return power(m, e, n);
    }

    // ===================== DECRYPTION =====================
    static BigInteger decrypt(BigInteger c, BigInteger d, BigInteger n) {

        // M = (C^d) mod n
        return power(c, d, n);
    }

    // ===================== MAIN FUNCTION =====================
    public static void main(String[] args) {

        BigInteger[] keys = new BigInteger[3]; // e, d, n

        // Generate keys
        generateKeys(keys);

        // Display keys
        System.out.println("Public Key (e, n): (" + keys[0] + ", " + keys[2] + ")");
        System.out.println("Private Key (d, n): (" + keys[1] + ", " + keys[2] + ")");

        // Message
        BigInteger M = new BigInteger("123");
        System.out.println("Original Message: " + M);

        // Encrypt
        BigInteger C = encrypt(M, keys[0], keys[2]);
        System.out.println("Encrypted Message: " + C);

        // Decrypt
        BigInteger decrypted = decrypt(C, keys[1], keys[2]);
        System.out.println("Decrypted Message: " + decrypted);
    }
}