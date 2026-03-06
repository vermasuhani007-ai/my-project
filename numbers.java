import java.util.Scanner;
public class numbers{
    static void main() {
        System.out.println("Please enter your first number");
        Scanner input = new Scanner(System.in);
        int firstnumber = input.nextInt();
        System.out.println("Enter your second number:");
        int secondnumber = input.nextInt();
        int sum = firstnumber + secondnumber;
        System.out.println("sum of two numbers provided are:" + sum);


    }