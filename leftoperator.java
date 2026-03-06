import java.util.Scanner;
public class leftoperator {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Please enter your first number: ");
        int x=input.nextInt();
        System.out.println("Please enter your second number: ");
        int y=input.nextInt();
        int z=x<<y;
        System.out.println("The result of your bitwise operator is: " +z);


    }
    
}
