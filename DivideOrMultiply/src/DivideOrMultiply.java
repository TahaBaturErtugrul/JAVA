import java.util.Scanner;


public class DivideOrMultiply {

    /**
    Ahmet and Zeynep are playing a game. First they are defining a number.
     If the number is even Ahmet is going to divide the number by 2.
     If the number is odd Zeynep is going to multiply by 3 the number and add 1 to that number.
     Ahmet and Zeynep writes all the changes that they make until they reach 1.
     n - starting number. 1 <= n <= 10000.
     Output Print the number and each of the number that they calculated until they reach 1.
     Example Run 1
     Input
     13
     Output
     13 40 20 10 5 16 8 4 2 1
     */
    
    
    public static void main(String[] args) {
        /*  
        1)sayıyı al
        2)çiftse 2 ye böl
        3)tekse 3le çarp 1 ekle
        4)her seferini yazdır 1 olunca bitir
        */
        
    
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    System.out.println(n);
    while(n>1){
        if(n%2==0){
        n=n/2;
        System.out.println(n);
        }
        else{
        n=n*3+1;
        System.out.println(n);
        }
    
    }
    }
   
}
