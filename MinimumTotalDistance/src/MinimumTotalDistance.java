import java.util.Scanner;
public class MinimumTotalDistance {

    /**
     Three people stand at positions x, y, and z on a number line. Find the meeting point that minimizes the total walking distance. 
     The meeting point is the middle value among the three numbers. Then print the sum of distances from each person to that point.
     (don't use math functions)
     
    Examples:

    Input: 1 2 10 Output: 9 

    Input: 7 3 5 Output: 4 
     */
    
    public static void main(String[] args) {
        /*
        1  5  12  -> nokta 5 olsun 4+7=12 ,6 olursa +1+1-1  ,4 olursa -1+1+1
        
        1)x y z yi gir
        2)ortancada buluşmalılar ort ata
        3)ortancayı bul her birinden çıkar toplamı yazdır
        */
        
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt(),y=sc.nextInt(),z=sc.nextInt();
        int middle;
        if((x<y&&y<z)||(z<y&&y<x)){
            middle=y;            
        }
        else if((x<z&&z<y)||(y<z&&z<x)){
            middle=z;
        }    
        else{
            middle=x;
        }
        
        //farklar negatif te çıkabilir mutlak değere çevirmelisin
        int diff1=middle-x;  
        if(diff1<0) diff1=-diff1;
        int diff2=middle-y;   
        if(diff2<0) diff2=-diff2;        
        int diff3=middle-z;   
        if(diff3<0) diff3=-diff3;   
        
        System.out.println(diff1+diff2+diff3);
    }    
}
