import java.util.Scanner;
public class DigitSum {

    /**
     You are going to get an integer number from the user and you need to find the sum of the digits of
    that number.
    The first line contains one integer, n (1 ≤ n ≤ 10000000).
    Output
    Print a number — sum of digits.
    Example Run 1
    Input
    1234
    Output
    10
     */
    public static void main(String[] args) {
        /*1)sayı al
        2)sum ata gerekicek
        3)124 %10 -> 4 son bas
        4)124 /10->12 bas kaydır ve 12%10->2 son bas
        5)sayı 0 dan büyük olduğu sürece sum+=sayı%10 sayı=sayı/10
        6)sumu yaz
        */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        while(n>0){
            sum+=n%10;
            n=n/10;
        }
        System.out.println(sum);
    }
    
}
