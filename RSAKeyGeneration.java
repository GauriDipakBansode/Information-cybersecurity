import java.util.Scanner;

public class RSAKeyGeneration {

    // Function to calculate GCD
    static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    // Function to find modular inverse of e mod phi
    static int modInverse(int e, int phi) {
        for (int d = 1; d < phi; d++) {
            if ((d * e) % phi == 1)
                return d;
        }
        return -1;
    }

    public static void main(String[] args) {

        // Step 1: Choose two prime numbers
        int p = 17;
        int q = 11;

        // Step 2: Compute n
        int n = p * q;

        // Step 3: Compute Euler’s Totient function
        int phi = (p - 1) * (q - 1);

        // Step 4: Choose public key exponent e
        int e = 7;
        if (gcd(e, phi) != 1) {
            System.out.println("e and phi(n) are not coprime");
            return;
        }

        // Step 5: Compute private key exponent d
        int d = modInverse(e, phi);

        // Output keys
        System.out.println("Public Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");
    }
}
