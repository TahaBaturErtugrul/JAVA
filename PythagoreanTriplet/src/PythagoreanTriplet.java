import java.util.Scanner;
public class PythagoreanTriplet {

    /**
     A Pythagorean triplet is a set of three natural numbers, a < b < c, for which,
    a^2 + b^2 = c^2
    For example,
    3^2 + 4^2 = 9 + 16 = 25 = 5^2
    
    Input The first line contains one integer, n = a + b + c (1 ≤ n ≤ 10000).
    Output Print three numbers – a b c. If there are multiple solutions, print the smallest b possible.

    Example Run 1

    Input
    12
    Output
    3
    4
    5
    */
    public static void main(String[] args) {
        /*
        1)sayıyı al
        2)3 değişken ata 
        3)a1 b1 c12345...n /a1 b2 c12345...n /a1 b3 c12345...n
        4)a<b<c ise a+b+c=n yi veriyosa ve kareleri toplamı sağlıyosa a b c yi yazdır
        !!! ) x y z veya x-1 y+1 z vb. de olabilir , en küçük b yi bul 
        5)sout( )
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int best_valueb=Integer.MAX_VALUE;
        int best_valuea=Integer.MAX_VALUE;
        int best_valuec=Integer.MAX_VALUE;
        for(int a=1;a<n;a++){
            for(int b=1;b<n;b++){
                //c için döngü açmaya gerek  yok a+b+c=N şartını if yerine c yi tanımlarken c'ye yaz
                int c=n-a-b;
                    if(a<b && b<c){
                        if(a*a+b*b==c*c){
                            if(b<best_valueb){
                                best_valueb=b;
                                best_valuea=a;
                                best_valuec=c;
                            }
                        }
                    }
            }
        }
        System.out.println(best_valuea);
        System.out.println(best_valueb);
        System.out.println(best_valuec);
    }
    
}
