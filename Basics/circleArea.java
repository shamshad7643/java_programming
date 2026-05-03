package Basics;
import java.util.Scanner;

public class circleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Radius enter karo: ");
        double r = sc.nextDouble();

        double area = 3.14 * r * r;

        System.out.println("Circle ka area = " + area);

        sc.close();
    }
}