package Basics;
// public class prinntStar {
//     public static void main(String[] args) {
//         for(int i = 1; i <= 5; i++){
//             for(int j = 1; j <= i; j++){
//                 System.out.print('*');
//             }
//             System.out.println();
//         }
//     }
// }

import java.util.Scanner;

public class prinntStar {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Please Enter the number");
      int num = sc.nextInt();
      for(int i = 1; i <= num; i++){
            for(int j = 1; j <= i; j++){
                System.out.print('*');
            }
            System.out.println();
        }

        
    }
}


