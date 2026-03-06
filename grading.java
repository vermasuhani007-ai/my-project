import java.util.Scanner;
public class grading {
    public static void main(String[] args) {
        System.out.println(" Please enter your marks: ");
        Scanner input=new Scanner(System.in);
        int marks=input.nextInt();
        if(marks>90){
            System.out.println("Grade A\nBest"); 
        }else if(marks>75){
            System.out.println("Grade B\nwell done");
        }else if(marks>60){
            System.out.println("Grade C");
        }else if(marks>30){
                System.out.println("Grade D");
            }  else{
                System.out.println("Grade F Needs Improvement");
            }
        

    }
    
}