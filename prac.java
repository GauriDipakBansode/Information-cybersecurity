import java.util.*;
import java.io.*;
import java.security.*;


public class prac{



    public static String inputData(Scanner sc){
        System.out.println("\nSelect input type:: ");
        System.out.println("1.Single word./n2.Full line.\n3.File input.\n");
        System.out.println("Enter choice:: ");

        int type = sc.nextInt();
        sc.nextLine();

        String data = "";

        try{
            if(type == 1){
                System.out.print("Enter word::  ");
                data = sc.nextLine();
                sc.nextLine();
            }else if(type == 2){
                System.out.print("Enter line:: ");
                data = sc.nextLine();
            }else if(type == 3){
                System.out.print("Enter path:: ");
                String path = sc.nextLine();
                File file = new File(path);

                Scanner fileReader = new Scanner(file);

                while(fileReader.hasNextLine()){
                    data += fileReader.nextLine() + "\n";
                }

                fileReader.close();
            }else{
                System.out.println("Invalid input");
            }
        }catch(Exception e){
            System.out.println("Error reading file!!");
        }


        return data;
    }

    public static boolean validate(String input){
        if(input == null || input.isEmpty()){
            System.out.println("Invalid input");
            return false;
        }

        return true;
    }

    public static String md5Hash(String input){

        try{
            MessageDigest md = MessageDigest.getInstance("MD5");
            
            md.update(input.getBytes());

            byte[] digest = md.digest();

            StringBuilder hexString = new StringBuilder();

            for(byte b : digest){

                String hex = Integer.toHexString(0xff & b);

                if(hex.length() == 1){
                    hexString.append('0');
                }

                hexString.append(hex);
            }

            return hexString.toString();

        }catch(NoSuchAlgorithmException e){
            e.printStackTrace();
        }


        return null;
        
    }
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        while(true){
            
            System.out.println("\n=====MD5 menu====\n");
            System.out.println("1.Input and generate hash.\n2.Exit.\n");

            System.out.println("Enter your choice:: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1){

                String input = inputData(sc);

                if(validate(input)){
                    String hash = md5Hash(input);

                    System.out.println("\nHash of the input string:");
                    System.out.println(hash);
                }


            }else if (choice == 2){
                System.out.println("Exiting...");
                break;
            }else{
                System.out.println("Invalid choice!!");
            }
        }
    }
    
}
