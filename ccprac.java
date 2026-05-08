import java.util.*;
import java.io.*;

public class ccprac {


    public static String fun(String s, int k){

        String result = "";
        int n = s.length();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);

            if(Character.isUpperCase(ch)){
                ch = (char)(((int)(ch)+k-65) % 26 + 65);

                result += ch;
            }else{
                ch = (char)(((int)(ch)+k-97) % 26 + 97);

                result += ch;
            }
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int ch = 0;

        while(ch<=3){
            System.out.println("\n====CC- MENU====\n");
            System.out.println("1.Word input.\n2.File input.\n3.Exit.\n");
            System.out.println("Enter your choice:: ");
            ch = sc.nextInt();

            String inputString = "";
            int  key = 0;
            String result = "";
            String path = "";
            switch(ch){

                
                case 1: 
                System.out.print("Enter word:: ");
                inputString = sc.next();
                System.out.print("Key:: ");
                key = sc.nextInt();
                
                result = fun(inputString, key);
                System.out.println("Text:: " + inputString + " ,key:: " + key);
                System.out.println("Encrypted text:: "+result);

                break;

                case 2: 

                try {
                System.out.print("Enter file path:: ");
                path = sc.next();
                System.out.println("enter key::");
                key = sc.nextInt();

                File file = new File(path);
                Scanner fileReader = new Scanner(file);

                while(fileReader.hasNextLine()){
                    inputString += fileReader.nextLine() + "\n";
                }

                result = fun(inputString, key);
                System.out.println("Text:: " + inputString + " ,key:: " + key);
                System.out.println("Encrypted text:: "+result);

                }catch(FileNotFoundException e){
                    System.out.println("File not found!!");
                }

                break;
            

                case 3: 
                System.out.println("\nExit\n");
                break;

                default:
                System.out.println("Invalid input");

            }
        }
    }
}
