import java.util.Scanner;
public class oddeven {
    public static void main(String[] args) {
        System.out.println("welcome to number checker. ");    
        System.out.println("please enter a number: ");
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        if(num%2==0){
            System.out.println("Number is even.");
        }else{
            System.out.println("Number is odd.");
        }
        

    }
    
}
