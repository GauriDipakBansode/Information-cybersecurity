import java.util.*;

public class hcPrac {

    public static int mod(int x){
        return (x % 26 + 26) %26;
    }

    public static int gcd(int a, int b){
        if(b == 0) return a;
        return gcd(b, a%b);
    }

    public static int inverseMode(int[][] key, int n, int det){

        for(int i=1;i<26;i++){
            if(((i*det)%26) == 1){
                return i;
            }
        }

        return -1;
    }

    public static void inputMatrix(int[][] key, int n, Scanner sc){
        
        System.out.println("Enter elements in key matrix between 0-25 only.");
        
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                key[i][j] = sc.nextInt();
            }
        }
    }

    public static int determinant(int[][] key, int n){

        int det = 0;

        if(n == 2){
            det = (key[0][0] * key[1][1]) - (key[0][1] * key[1][0]);
        }else{
            det = (key[0][0]*((key[1][1]*key[2][2])-(key[1][2]*key[2][1])))
                 -(key[0][1]*((key[1][0]*key[2][2])-(key[1][2]*key[2][0])))
                 +(key[0][2]*((key[1][0]*key[2][1])-(key[1][1]*key[2][0])));
        }
        return det;
    }

    public static void adjoint(int[][] key, int n, int[][] adj){

        adj[0][0] = ((key[1][1]*key[2][2])-(key[1][2]*key[2][1]));
        adj[0][1] = -((key[1][0]*key[2][2])-(key[1][2]*key[2][0]));
        adj[0][2] = ((key[1][0]*key[2][1])-(key[1][1]*key[2][0]));

        adj[1][0] = -((key[0][1]*key[2][2])-(key[0][2]*key[2][1]));
        adj[1][1] = ((key[0][0]*key[2][2])-(key[0][2]*key[2][0]));
        adj[1][2] = -((key[0][0]*key[2][1])-(key[0][1]*key[2][0]));

        adj[2][0] = ((key[0][1]*key[1][2])-(key[0][2]*key[1][1]));
        adj[2][1] = -((key[0][0]*key[1][2])-(key[0][2]*key[1][0]));
        adj[2][2] = ((key[0][0]*key[1][1])-(key[1][0]*key[0][1]));
    }

    public static boolean inverse(int[][] key, int n, int det, int[][] ivs){

        det = mod(det);

        if(gcd(det, 26) != 1){
            System.out.println("Inverse does not exists!!");
            return false;
        }

        int invMode = inverseMode(key, n, det);

        if(n == 2){
            ivs[0][0] = key[1][1];
            ivs[1][1] = key[0][0];

            ivs[0][1] = -key[0][1];
            ivs[1][0] = -key[1][0];

            for(int i=0;i<2;i++){
                for(int j=0;j<2;j++){
                    ivs[i][j] = mod(ivs[i][j] * invMode);
                }
            }
        }else{

            int[][] adj = new int[3][3];
            adjoint(key, n, adj);

            for(int i = 0; i < 3; i++){
                for(int j = i + 1; j < 3; j++){
                    int temp = adj[i][j];
                    adj[i][j] = adj[j][i];
                    adj[j][i] = temp;
                }
            }

            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    ivs[i][j] = mod(adj[i][j] * invMode);
                }
            }
        }

        return true;
    }


    public static String process(int[][] k, String t, int n){

        
        String r = "";
        
        while(t.length() %n !=0){
            t += 'X';
        }

        int l = t.length();

        for(int i=0;i<l;i+=n){

            for(int row=0;row<n;row++){
                int sum = 0;
                for(int col=0;col<n;col++){

                    int val = (t.charAt(i+col) - 'A');

                    sum += (val * k[row][col]);
                }

                r += (char)(mod(sum) + 'A');
            }
        }
        

        return r;
    }

    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text:: ");
        String text = sc.nextLine().toUpperCase();


        System.out.print("Enter size:: ");
        int n = sc.nextInt();
        int[][] key = new int[n][n];
        
        inputMatrix(key, n, sc);

        int det = determinant(key, n);
        det = mod(det);
        int[][] invrs = new int[n][n];
        if(!inverse(key, n, det, invrs)) return;

        String result = process(key, text, n);
        System.out.println("Encryption::  "+ result);

        System.out.println("Decryption:: "+ process(invrs, result, n));

    }
}
