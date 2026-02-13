import java.util.Scanner;
public class Find_kth_valid_number {

    /**
     "Consider the infinite sequence of natural numbers: 1, 2, 3, 4, 5, …. From this sequence, 
     * remove all numbers that are divisible by 3 or contain the digit 3. 
     * What is the k-th number in the remaining sequence?"
     */
    public static void main(String[] args) {
        /*
         3 6 9 23 30 31 ...39 43 113 133
        1)k yı al count ata
        2)i=1
        3)while(i%3!=0):
            a=true
            while(i>0):
                if(i%10==3):
                    a=false
                i=i/10
            while(a=true):   
                count++
            i++
            if(count==k):sout(i)
        */
        
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        int count=0;
        int i=1;
        while(true){
            boolean a=true;
            if(i%3==0) a=false;
            
            //kontrol ederken i yi etkilememesi için tempi ye aktar
            int tempi=i;
            while(tempi>0){
                if(tempi%10==3){
                    a=false;
                }
                tempi /= 10;
            }
            if(a==true){
                count++;    
            }
            
            if(count==k) {
                System.out.print(i);
                break;
            }
            i++;
        }
    }
    
}
