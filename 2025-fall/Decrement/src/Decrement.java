import java.util.Scanner;
public class Decrement {

    /**
    You need to take 2 number as an input. First number is the starting number and the second number is the
    decrement amount. You need to print positive numbers from starting number to the smallest positive
    number.
    Input
    a - starting number 1 <= a <= 10000 b - decrement amount -10000 <= b < 0
    Output
    Each positive number starting from a and decremented by b all the time.
    Example Run 1
    Input
    11 -3
    Output
    11
    8
    5
    2
     */
    public static void main(String[] args) {
        /*1)sayıyı al ,decremnti al
        2)sayıdan başla 0dan büyük olduğu sürece b azaltarak yazdır 
        */
        
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        for(int i=a;i>0;i=i+b){
            System.out.println(i);
        }
    }
    
}
