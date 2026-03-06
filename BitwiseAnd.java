import java.util.Scanner;
public class BitwiseAnd{
    public static void main(String[] args) {
        System.out.println("Welcome to Bitwise operators");
        System.out.println("Please enter your first number: ");
        Scanner input= new Scanner(System.in);
        int x=input.nextInt();
        System.out.println("Please enter your second number: ");
        int y=input.nextInt();
        int z=x&y;
        System.out.println("The bitwise value of x and y is: " +z);
    }

}