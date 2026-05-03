package Basics;
public class reverse {
    public static void main(String[] args) {
        int num = 10899;

        while(num > 0){
            int lastnumber = num % 10;
            System.out.print(lastnumber);
            num = num / 10;
        }
        System.out.println();
    }
}
