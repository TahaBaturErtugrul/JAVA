import java.util.Scanner;
public class Increasing_digits_check {

    /**
     "Given a number, check the following:
    If the number has only one digit → print nothing.
    If every digit is strictly greater than the previous one (like 12345) → print YES.
    Otherwise → print NO."
    
    Input: 7     Output: 
    Input: 12345 Output: YES
    Input: 1325  Output: NO
    
     */
    public static void main(String[] args) {
        /*
        num/10 -> son bas sil  ,  num%10 ->son bas.
        tersten git
        
        1)num al
        2)count ata
        3)if(num<10):
            return
        prev=10
        4)while(num>0):
            a=num%10
            if(a>=prev):
                sout(no)
                break
            num=num/10  
        
          Sout(true)
        */
        
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int count=0;
        if(num<10){
            return;
            //void main den çık
        }
        int prev=10;
        while(num>0){
            int a=num%10;
            if(a>=prev){
                System.out.println("no");
                return;
            }
            prev=a;
            num=num/10;
        }
        System.out.println("yes");             
    }
    
}
