import java.util.Scanner;
public class swap{

public static void main(String[] args) {
    Scanner input =new Scanner(System.in);
    System.out.println("welcome to swapping numbers.");
    System.out.println("enter your first number: ");
    int a=input.nextInt();
    System.out.println("enter your second number: ");
    int b=input.nextInt();
    int c=a; //a ka vlue c mein and a ka dabba khali
     a=b; // b ka value a mein and a ka dabba khali
     b=c; //ab c ka value b m jo a ke equal tha
System.out.println(a);
System.out.println(b);

}
}