import java.util.*;


public class Main{
    public static void main(String[] args){
 System.out.println("Enter your name:");
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();
    System.out.print("Good Morning "+ name);
    System.out.print(" also tell me your age");
    int age = sc.nextInt();
    System.out.println("Your age is:" + age);
    }

}