import java.util.*;
import java.io.*;

public class pfPrac {

    public static StringBuilder input(Scanner sc){

        String text = "";
        
        System.out.println("\n====Menu play_Fair====\n");
        System.out.println("1.word.\n2.File.\n3.Exit.\n");
        System.out.println("Enter your choice:: ");

        int ch = sc.nextInt();
        
        try {

            if(ch == 1){
                text = sc.next();
                sc.nextLine();
            }else if(ch == 2){
                String path = sc.next();
                File file = new File(path);
                Scanner fileReader = new Scanner(file);
                text = "";
                while(fileReader.hasNextLine()){
                    text += fileReader.nextLine() + "\n";
                }
                fileReader.close();
            }
        }catch(Exception e){
            System.out.println("File not found!!");
        }
        

        return new StringBuilder(text);
    }

    public static boolean valide(StringBuilder s){

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!Character.isLetter(ch) && !(ch == ' ')){
                return false;
            }
        }

        return true;
    }

    public static void lowerCase(StringBuilder s){

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch>='A' && ch<='Z'){
                s.setCharAt(i, (char)(ch+32));
            }
        }
    }

    public static void removeSpace(StringBuilder s){
        StringBuilder ans = new StringBuilder();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch != ' '){
                ans.append(ch);
            }
        }
        s.setLength(0);
        s.append(ans);
    }

    public static void removeDuplicate(StringBuilder s){

        for(int i=0;i<s.length()-1;i+=2){
            char c = s.charAt(i);
            char ch = s.charAt(i+1);

            if(c==ch){
                s.insert(i+1, 'x');
            }
        }
    }

    public static void prepare(StringBuilder s){
        int n = s.length();

        if(n%2!=0){
            s.append('x');
        }
    }

    public static void generateKeyMatrix(char[][] keyt, StringBuilder key){
        int[] hash = new int[26];
        int n = key.length();

        for(int i=0;i<n;i++){
            
            char c = key.charAt(i);

            if(c != 'j'){
                hash[c-'a'] = 2;
            }
        }
        hash['j'-'a'] = 1;
        int i=0, j=0;
        for(int k=0;k<n;k++){
            char ch = key.charAt(k);

            if(hash[ch-'a'] == 2){
                hash[ch-'a']--;

                keyt[i][j++] = ch;

                if(j==5){
                    i++;
                    j=0;
                }
            }
        }

        for(int k=0;k<26;k++){
            if(hash[k] == 0){
                keyt[i][j++] = (char)(k+'a');
                
                if(j==5){
                    i++;
                    j=0;
                }
            }
        }
    }

    public static void search(char[][] keyt, char a, char b, int[] arr){

        if(a == 'j') a='i';
        if(b == 'j') b='i';

        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                if(keyt[i][j] == a){
                    arr[0] = i;
                    arr[1] = j;
                }else if(keyt[i][j] == b){
                    arr[2] = i;
                    arr[3] = j;
                }
            }
        }
    }

    public static StringBuilder encrypt(char[][] keyt, StringBuilder text){

        int arr[] = new int[4];
        for(int i=0;i<text.length();i+=2){
            char c = text.charAt(i);
            char ch = text.charAt(i+1);

            search(keyt, c, ch, arr);

            if(arr[0]==arr[2]){
                text.setCharAt(i, keyt[arr[0]][(arr[1]+1)%5]);
                text.setCharAt(i+1, keyt[arr[2]][(arr[3]+1)%5]);
            }else if(arr[1]== arr[3]){
                text.setCharAt(i, keyt[(arr[0]+1)%5][arr[1]]);
                text.setCharAt(i+1, keyt[(arr[2]+1)%5][arr[1]]);
            }else{
                text.setCharAt(i, keyt[arr[0]][arr[3]]);
                text.setCharAt(i+1, keyt[arr[2]][arr[1]]);
            }
        }

        return text;
    }

    public static StringBuilder decrypt(char[][] keyt, StringBuilder text){

        int arr[] = new int[4];
        for(int i=0;i<text.length();i+=2){
            char c = text.charAt(i);
            char ch = text.charAt(i+1);

            search(keyt, c, ch, arr);

            if(arr[0]==arr[2]){
                text.setCharAt(i, keyt[arr[0]][(arr[1]+4)%5]);
                text.setCharAt(i+1, keyt[arr[2]][(arr[3]+4)%5]);
            }else if(arr[1]== arr[3]){
                text.setCharAt(i, keyt[(arr[0]+4)%5][arr[1]]);
                text.setCharAt(i+1, keyt[(arr[2]+4)%5][arr[1]]);
            }else{
                text.setCharAt(i, keyt[arr[0]][arr[3]]);
                text.setCharAt(i+1, keyt[arr[2]][arr[1]]);
            }
        }

        return text;
    }




    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        StringBuilder text = input(sc);
        System.out.print("Enter key:: ");
        StringBuilder key = new StringBuilder(sc.next());

        if(!(valide(text)) || !valide(key)) return;


        lowerCase(text);
        lowerCase(key);

        removeSpace(text);
        removeSpace(key);

        removeDuplicate(text);
        prepare(text);

        char keyt[][] = new char[5][5];
        generateKeyMatrix(keyt, key);

        text = encrypt(keyt, text);
        System.out.println("Encrypted text:: "+text);

        System.out.println("Processed text: " + text);

        text = decrypt(keyt, text);
        System.out.println("Decrypted text:: "+text);
    }
}
