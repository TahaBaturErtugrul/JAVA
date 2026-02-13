import java.util.Scanner;
public class VendingMachineChange {

    /**
     The user enters an amount between 1 
    cent and 99 cents.
     The program determines a combination of 
    least number of coins equal to that 
    amount.
     For example, 55 cents can be two 
    quarters and one nickel.
     */
    public static void main(String[] args) {
        /*
        1 5 10 25 50 
        1)num al
        2)count50 count25 count10 count5 count1 
        3)count50=num/50 num=num%50
        4)count25=num/25 num=num%25
        5)count10=num/10 num=num%10
        6)count5=num/5 num=num%5
        5)count1=num/1 num=num%1
        7)count50 "fifty cent"  count25 "twentyfive cent"  count10 "ten cent"  count5 "five cent"  count1 "one cent"  
        */
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int count50, count25 ,count10, count5, count1=0;
        count50=num/50 ;
        num=num%50;
        count25=num/25 ;
        num=num%25;
        count10=num/10 ;
        num=num%10;
        count5=num/5 ;
        num=num%5;
        count1=num/1 ;
        
        System.out.print(count50 + "fifty cent " + count25+ "twentyfive cent "+  count10 +"ten cent " + count5 +"five cent " + count1 +"one cent "  );
    }
    
}
