package Basics;
public class printCharacter {
    public static void main(String[] args) {
        
   
    int n = 4;   // yaha fix value de di
        char ch = 'A';

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
 }
