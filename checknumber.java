import java.util.Scanner;
public class checknumber{
    /**
     * @param args
     */
    public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("please enter a number: ");
    int x=input.nextInt();
    if(x>0){
        System.out.println("x is positive");
    }
        else if(x==0){
        System.out.println("x is zero");
        }
    else{
        System.out.println("x is negative");
    }

    }
}
