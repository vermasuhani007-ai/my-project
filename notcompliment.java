import java.util.Scanner;
public class notcompliment {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Please enter your number: ");
        int x=input.nextInt();
        //iska mtlb hota hai not x usually negation hojaayega or +1
        int y=~x;
        System.out.println("The result of your bitwise operator is: " +y);


    }
    
}
