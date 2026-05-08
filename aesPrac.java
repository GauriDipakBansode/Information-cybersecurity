import javax.crypto.*;

import java.security.SecureRandom;
import java.util.*;
import javax.crypto.spec.*;


public class aesPrac {



    public static byte[] encrypt(String data, SecretKey key, String transformation, byte[] iv) throws Exception{

        Cipher cipher = Cipher.getInstance(transformation);

        if(iv != null){
            cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
        }else{
            cipher.init(Cipher.ENCRYPT_MODE, key);
        }

        
        return cipher.doFinal(data.getBytes());
    }


    public static String decrypt(byte[] enc, SecretKey key, String transformation, byte[] iv) throws Exception{

        Cipher cipher = Cipher.getInstance(transformation);

        if(iv != null){
            cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
        }else{
            cipher.init(Cipher.DECRYPT_MODE, key);
        }

        return new String(cipher.doFinal(enc));
    }


    public static void cbc(String m, SecretKey k) throws Exception{
        String transformation = "AES/CBC/PKCS5Padding";
        System.out.println("\n"+transformation+"\n");

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        byte[] enc = encrypt(m, k, transformation, iv);

        String encry = Base64.getEncoder().encodeToString(enc);

        String dec = decrypt((Base64.getDecoder().decode(encry)), k, transformation, iv);

        System.out.println("Encrypted:: " + encry);
        System.out.println("Decrypted:: " + dec);

    }

    public static void cfb(String m, SecretKey k) throws Exception{

        String trs = "AES/CFB/NoPadding";
        System.out.println("\n"+trs+"\n");

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        byte[] enc = encrypt(m, k, trs, iv);
        String e = Base64.getEncoder().encodeToString(enc);

        String d = decrypt(Base64.getDecoder().decode(e), k, trs, iv);

        System.out.println("Encry:: "+ e);
        System.out.println("decry:: "+ d);

    }


    public static void ecb(String m, SecretKey key) throws Exception{

        String transformation = "AES/ECB/PKCS5Padding";
        System.out.println("\n"+transformation+"\n");

        byte[] enc = encrypt(m, key, transformation, null);
        String encrypted = Base64.getEncoder().encodeToString(enc);

        String dec = decrypt(Base64.getDecoder().decode(encrypted), key, transformation, null);

        
        System.out.println("Encryted:: "+ encrypted);
        System.out.println("Decrypted:: "+dec);

    }

    public static void ofb(String m, SecretKey k) throws Exception{
        String t = "AES/OFB/NoPadding";
        System.out.println("\n"+t+"\n");
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        byte[] enc = encrypt(m, k, t, iv);
        String e = Base64.getEncoder().encodeToString(enc);

        String d = decrypt(Base64.getDecoder().decode(e), k, t, iv);

        System.out.println("Encryted:: "+ e);
        System.out.println("Decrypted:: "+d);
    }

    public static void ctr(String m, SecretKey k) throws Exception{
        String t = "AES/CTR/NoPadding";

        System.out.println("\n"+t+"\n");

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        byte[] enc = encrypt(m, k, t, iv);
        String e = Base64.getEncoder().encodeToString(enc);

        String d = decrypt(Base64.getDecoder().decode(e), k, t, iv);

        System.out.println("Encryted:: "+ e);
        System.out.println("Decrypted:: "+d);
    }


    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);

        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        System.out.print("Enter key from 128 || 196 || 256 ::");
        int k = sc.nextInt();
        keyGen.init(k);
        SecretKey key = keyGen.generateKey();


        System.out.print("Enter your message:: ");
        String message = sc.next();


        while(true){
            System.out.print("\n====AES Mode Menu====\n");
            System.out.println("1.ECB\n2.CBC\n3.CFB\n4.OFB\n5.CTR\n6.Exit\n");
            System.out.println("Enter your choice::  ");
            int ch = sc.nextInt();

            if(ch == 6){
                System.out.println("Exit!!..");
                break;
            }

            switch(ch){

                case 1: ecb(message, key); break;
                case 2: cbc(message, key); break;
                case 3: cfb(message, key); break;
                case 4: ofb(message, key); break;
                case 5: ctr(message, key); break;

                default: System.out.println("Invalid choice..");
            }
        }

    }
}
