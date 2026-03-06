import java.util.Scanner;
public class greatestnum {
    public static void main(String[] args) {
        System.out.println("Please enter three numbers: ");
    Scanner input=new Scanner(System.in);
    int x= input.nextInt();
    System.out.println("x is: " + x);
    int y=input.nextInt();
    System.out.println("y is: " + y);
    int z=input.nextInt();
    System.out.println("z is: " + z);
    if(x>y && x>z ){
        System.out.println("x is greatest");
    } else if (y>x && y>z ){
         System.out.println("y is greatest");
    } else{
        System.out.println("z is greatest");
    }
        
    }
   }
