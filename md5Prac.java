import java.util.*;
import java.security.*;
import java.io.*;

public class md5Prac {
    
    public static String input(Scanner sc){
        String s = "";

        System.out.println("\n==Menu for input==\n");
        System.out.println("1.Word.\n2.File.\n3.Exit.\n");
        System.out.println("Enter your choice:: ");
        int ch = sc.nextInt();

        try{
            if(ch == 1){
                System.out.print("Enter word:: ");
                s = sc.next();
            }else if(ch == 2){
                System.out.print("Enter file path :: ");
                String path = sc.next();
                File file = new File(path);
                Scanner fr = new Scanner(file);

                while(fr.hasNextLine()){
                    s += fr.nextLine();
                }

                fr.close();
            }else if(ch == 3){
                System.out.println("Exiting...");
                return "";
            }else{
                System.out.println("Invalid choice..");
            }
        }catch(Exception e){
            System.out.println("Input is not found!!");
        }

        return s;
    }

    public static String md5(String is){
        String s = "";

        try{
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(is.getBytes());
            byte[] digest = md.digest();

            for(byte b : digest){
                String hex = Integer.toHexString(0xFF & b);
                if(hex.length() == 1){
                    s+='0';
                }

                s+=hex;
            }

        }catch(NoSuchAlgorithmException e){
            System.out.println("Not such algorithm");
        }


        return s;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String is = input(sc);

        String hash = md5(is);

        System.out.println("Input string:: " + is);
        System.out.println("Hash:: "+ hash);
    }
}
