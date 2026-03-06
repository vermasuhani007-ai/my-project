import java.util.Scanner;
public class agegroup{
    public static void main(String args[]){
        System.out.println("Please enter your age: ");
        Scanner input=new Scanner (System.in);
        int age=input.nextInt();
        if(age<13){
            System.out.println("You are a child hehe");
        }else if(age<20){
            System.out.println("You are a teen yoo");
        }else if(age<60){
            System.out.println("You are an adult");
        }else{
            System.out.println("You are a budhauu");
        }
    }
    

}






















