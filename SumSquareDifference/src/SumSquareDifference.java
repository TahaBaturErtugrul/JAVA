import java.util.Scanner;

public class SumSquareDifference {

    /**
    The sum of the squares of the first 10 natural numbers is, 1^2 + 2^2 + ... + 10^2 = 385.

    The square of the sum of the first 10 natural numbers is, (1 + 2 + ... + 10)^2 = 55^2 = 3025.

    Hence the difference between the sum of the squares of the first ten natural numbers and the square of the sum is: 3025 - 385 = 2640.

    Find the difference between the sum of the squares of the value N and the square of the sum.

    Input The first line contains one integer, n (1 ≤ n ≤ 100).
    Output Print a single number – the answer to the problem.

    Example Run 1
    Input
    10
    Output
    2640
     */
    public static void main(String[] args) {
        /*
        1)miktar al
        2)sum değişkeni ata ,sum2 değişkeni ata
        3)miktar kadar döngüde kullanıcıdan sayı al
        4)sum a sayı*sayıyı ekle , sum2ye sayı yı ekle
        5)sum2*sum2-sum u yazdır
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        int sum=0;
        int sum2=0;
        for(int i=1;i<=n;i++){
            sum+=i*i;
            sum2+=i;
        }
        System.out.println(sum2*sum2-sum);
    }
    
}
