import java.util.Scanner;
public class multiplicationtable {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int x=input.nextInt();
        System.out.println("Enter any number to multiply: ");
        //functions/methods bnnane ka try krna hai
    printmultiplicationtable(x);
    }
    public static void printmultiplicationtable(int x){
        int i=1;
        while(i<=10){
            i++;
            System.out.println( x + "X" + "=" + (x * i));
        }

    }

}
