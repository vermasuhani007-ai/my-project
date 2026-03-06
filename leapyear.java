import java.util.Scanner;
public class leapyear {
    /**
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("Enter a year:");
        Scanner input=new Scanner(System.in);

        int x= input.nextInt();
        if(x%4==0 && x%100 !=0 || x%400==0 ){
            System.out.println("x is a leap year");
        }else{
            System.out.println("x is not a leap year ");
        }



        
    }
    
}
