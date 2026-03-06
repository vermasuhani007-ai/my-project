import java.util.Scanner;
public class bitwiseoddeven {
    public static void main(String[] args) {
        System.out.println("Enter your first number: ");
        Scanner input=new Scanner(System.in);
        int x=input.nextInt();
        if((x & 1)==0){
            /*and operator check karta hai number ka last bit,toh last bit agar 0 aaya wo even or 1 aaya toh odd 
            and operator jb lgaaye toh hm yeh smjh skte hai ki x ka last bit agar 1 hua toh odd else even
            dkeho hm x&1 isliye kr rhe h ki x kch bhi number ho eg:- 110001001 or agr iska and hm 1 se kraa de toh
            mtlb ki hm wo number or 1 ka and kraa rhe h sir ek 1 hone ka mtlb hai ki 1 k aage saare zeroes hai 
            utne jitne wo number x m digits hai jaise humaare pss hai 110001001 or iska and hm 1 se kra rhe hai toh
            wo hojaayega 00000001 & 110001001 toh kaam bs last bit hi krega baaki sb zero hojaayega toh uske according last
            bit agr 0 aay aya 1 uss hissaab se odd even decide krenge*/
            System.out.println("Number is even");

        }else{
            System.out.println("Number is odd");
        }

    }
    
}
