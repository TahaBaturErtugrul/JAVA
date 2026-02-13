import java.util.Scanner;
public class Factorial {

    /**
     You need to calculate the factorial of the given number. For example if the number is 6 then you need to
    calculate 6! = 6 * 5 * 4 * 3 * 2 * 1
    Input
    n - number 1 <= n <= 20
    Output
    result - n!
     */
    public static void main(String[] args) {
        /*
        1)sayıyı al
        2)çarpımı tutmak için değişken ata
        3)sayıdan 1 e doğru azaltarak çarpım değişkenine herbirini ekle
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int mult=1;
        for(int i=n;i>0;i--){
            mult*=i;
        }
        System.out.println(mult);
  
    }
    
}
