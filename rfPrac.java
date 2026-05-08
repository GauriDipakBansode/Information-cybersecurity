import java.util.*;

public abstract class rfPrac {

    public static String en(String text, int key){

        String re = "";
        char[][] rail = new char[key][text.length()];
        int n = text.length();

        for(int i=0;i<key;i++){
            Arrays.fill(rail[i], '\n');
        }

        boolean setdown = false;
        int col = 0, row = 0;

        for(int i=0;i<n;i++){
            char c = text.charAt(i);

            if(row == 0 || row == key-1){
                setdown = !setdown;
            }

            rail[row][col++] = c;
            if(setdown){
                row++;
            }else{
                row--;
            }
        }

        for(int i=0;i<key;i++){
            for(int j=0;j<n;j++){
                char c = rail[i][j];

                if(c!='\n'){
                    re += c;
                }
            }
        }

        return re;
    }




    public static String de(String text, int key){
        String re = "";
        int n = text.length();
        char[][] rail = new char[key][n];

        for(int i=0;i<key;i++){
            Arrays.fill(rail[i], '\n');
        }

        int col = 0, row = 0;
        boolean setdown = true;
        for(int i=0;i<n;i++){
            char c = text.charAt(i);

            if(row == 0){
                setdown = true;
            }
            if(row == key-1){
                setdown = false;
            }

            rail[row][col++] = '*'; 

            if(setdown){
                row++;
            }else{
                row--;
            }
        }

        int index = 0;

        for(int i=0;i<key;i++){
            for(int j=0;j<n;j++){
                char c = rail[i][j];
                if(c=='*' && index<n){
                    rail[i][j] = text.charAt(index++);
                }
            }
        }

        row = 0;
        col = 0;

        for(int i=0;i<n;i++){
            if(row == 0){
                setdown = true;
            }

            if(row == key-1){
                setdown = false;
            }

            re += rail[row][col++];
            if(setdown){
                row++;
            }else{
                row--;
            }
        }


        return re;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter string:: ");
        String text = sc.next();

        System.out.print("Enter key:: ");
        int key = sc.nextInt();
        while(true){
            System.out.print("\n===RailFence_Menu===\n");
            System.out.println("\n1.Encryption.\n2.Decryption.\n3.Exit\n");
            System.out.println("Enter your choice:: ");
            int ch = sc.nextInt();

            if(ch == 1){

                String result = en(text, key);
                System.out.println("Encrypted:: "+ result);
            }else if(ch == 2){
                String result = de(text, key);
                System.out.println("Encrypted:: "+ result);
            }else if (ch == 3){
                System.out.println("Exit");
            }else{
                System.out.println("Invalid input");
                break;
            }
        }
    }
}
