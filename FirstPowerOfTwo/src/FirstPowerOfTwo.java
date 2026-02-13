import java.util.Scanner;
public class FirstPowerOfTwo {

    /**
     You are going to get an integer number from the user and you need to find the first integer number
    which is a power of two and greater then the given number.
    The first line contains one integer, n (1 ≤ n ≤ 10000000).
    Output
    Print a number — power of two greater than n.
    Example Run 1
    Input
    32
    Output
    64
     */
    public static void main(String[] args) {
        /*
        1)sayıyı al
        2)mult değişkeni ata 
        3)döngüyle 2yi sürekli multa at
        4)mult>2 döngüyü kır
        5)mult u yaz
        */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int mult=1;
        while(mult<=n){
            mult*=2;
        }
        System.out.println(mult);
    }
    
}
