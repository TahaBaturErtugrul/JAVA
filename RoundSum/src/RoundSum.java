import java.util.Scanner;
public class RoundSum {

    /**
     Write a program that reads three integers , calculates their sum, and then rounds the sum to the nearest multiple of 10.

    Example 1: If the sum is 14, the nearest multiple of 10 is 10.

    Example 2: If the sum is 16, the nearest multiple of 10 is 20.

    Example 3: If the sum is 25, the nearest multiple of 10 is 30.
     */
    public static void main(String[] args) {
        /*
        1)a b c al
        2)sum=a+b+c
        3)son bas. bak sum%10
        4)if(sum%10<5):
            sout(sum-(sum%10))
        else:
            sout(sum+(10-sum%10))
        */
        
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt() , b=sc.nextInt(),c=sc.nextInt();
        int sum=a+b+c;
        int k=sum%10;
        if(k<5){
            System.out.println(sum-k);
        }
        else{
            System.out.println(sum+(10-k));
        }
    } 
}
