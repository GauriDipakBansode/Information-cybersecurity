import java.util.*;
import java.math.*;

public class rsawol {

    public static boolean isPrime(BigInteger n){
        
        if(n.compareTo(BigInteger.TWO) < 0){
            return false;
        }

        for(BigInteger i = BigInteger.TWO;
            i.multiply(i).compareTo(n) <= 0;
            i = i.add(BigInteger.ONE)){

                if(n.mod(i).equals(BigInteger.ZERO)){
                    return false;
                }
        }

        return true;
    } 


    public static BigInteger power(BigInteger base, BigInteger expo, BigInteger n){

        BigInteger result = BigInteger.ONE;

        base = base.mod(n);

        while(expo.compareTo(BigInteger.ZERO) > 0){

            if(expo.mod(BigInteger.TWO).equals(BigInteger.ONE)){
                result = (result.multiply(base)).mod(n);
            }

            base = base.multiply(base).mod(n);

            expo = expo.divide(BigInteger.TWO);

        }

        return result;
    }

    public static BigInteger Pw(BigInteger base, BigInteger expo, BigInteger n){
        return base.modPow(expo, n);
    }

    
    public static BigInteger mi(BigInteger e, BigInteger n){
        return e.modInverse(n);
    }


    public static BigInteger modInverse(BigInteger b, BigInteger n){

        BigInteger r = BigInteger.ZERO;
        BigInteger q = BigInteger.ZERO;

        BigInteger t1 = BigInteger.ZERO;
        BigInteger t2 = BigInteger.ONE;
        BigInteger t3 = BigInteger.ZERO;

        BigInteger m = n;

        while(b.compareTo(BigInteger.ZERO) > 0){

            
            q = n.divide(b);
            r = n.mod(b);
            t3 = t1.subtract(t2.multiply(q));
            

            n = b;
            b = r;
            
            t1 = t2;
            t2 = t3;

        }

        

        if(!(n.equals(BigInteger.ONE))){
             return BigInteger.valueOf(-1);
        }

        System.out.println("1........T1 === " + t1);
        if(t1.compareTo(BigInteger.ZERO) < 0){
            t1 = t1.add(m);
        }

        System.out.println("2........T1 === " + t1);

        return t1;
    }
    
    public static void generateKey(BigInteger[] key, Scanner sc){

        System.out.print("Enter first prime:: ");
        BigInteger p = sc.nextBigInteger();

        System.out.print("Enter sec prime:: ");
        BigInteger q = sc.nextBigInteger();

        if(!(isPrime(p)) || !(isPrime(q))){
            System.out.println("Not prime!!");
            return;
        }

        BigInteger n = p.multiply(q);
        System.out.println("n = pxq:: " + n);

        BigInteger m = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
        System.out.println("m = (p-1)(q-1) :: "+ m);

        BigInteger e = BigInteger.ZERO;

        for(e = new BigInteger("2");
            e.compareTo(m) < 0;
            e = e.add(BigInteger.ONE)){

            if(e.gcd(m).equals(BigInteger.ONE)){
                break;
            }
        }

        System.out.println("e = " + e);

        BigInteger d = mi(e, m);

        System.out.println("d = " + d);

        key[0] = e;
        key[1] = d;
        key[2] = n;

    }


    public static BigInteger en(BigInteger m, BigInteger e, BigInteger n){
        return Pw(m, e, n);
    }

    public static BigInteger de(BigInteger m, BigInteger e, BigInteger n){
        return Pw(m, e, n);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        BigInteger key[] = new BigInteger[3];  //e, d, n

        generateKey(key, sc);

        System.out.println("Private key :: e - " + key[0] +", n - "+key[2]);
        System.out.println("Public key :: d - " + key[1] +", n - "+key[2]);

        System.out.println("Enter message ");
        BigInteger m = sc.nextBigInteger();

        System.out.println("Encryption:: " + en(m, key[0], key[2]));
        System.out.println("Decryption:: " + de(en(m, key[0], key[2]), key[1], key[2]));

    }
}
