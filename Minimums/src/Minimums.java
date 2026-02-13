import java.util.Scanner;
public class Minimums {

    /**
      You are going to get numbers from the user until the user is going to enter 0. (0 is not included)
    Input
    Numbers until user enters 0. (There are at least 2 numbers before 0 for sure)
    Output
    a - minimum number b - second minimum number
    Example Run 1
    Input
    8 2 4 1 3 9 7 0
    Output
    1 2
     */
    public static void main(String[] args) {
        /*
        1)min ve min 2 yi ata
        2)döngü içinde numara al
        3)numara min den küçükse min2=min ve min=sayı olur  / numara min2den küçükse min2=sayı
        4)numara 0 sa döngüyü kır
        5)min1 ve min2yi yazdır
        */
        
        Scanner sc=new Scanner(System.in);
        
        int min=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;
        while(true){
            int num=sc.nextInt();
            
            //bunu önce yaz ki num 0 sa diğer iflere hiç geçmesin
            if(num==0){
                break;
            }
            
            if(num<min){
                min2=min;
                min=num;
            } 
            else if(num<min2){
                min2=num;
            } 
        }
        System.out.println(min+" "+min2);
        
    }
    
}
