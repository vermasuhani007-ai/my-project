import java.util.Scanner;
public class arithmetic{
/**
 * @param args
 */
public static void main(String[]args) {
 Scanner input = new Scanner(System.in);
 int x = input.nextInt();
 int y = input.nextInt();
 int add = x + y;
 int sub = x - y;
 int multiply = x * y;
 int division = x/y;
 int remainder = x%y;
 System.out.println(add);
 System.out.println(sub);
 System.out.println(multiply);
 System.out.println(division);
 System.out.println(remainder);
 }
}