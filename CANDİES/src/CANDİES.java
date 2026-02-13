import java.util.Scanner;

/* 1)problemi adımlara böl
   2)her adımda isteneni anla , kullaman gerkenleri düşün 
   3)kullanman gerkenlerle kaba taslak kod yaz  
   4)koddaki eksikleri düzelt
   5)final kodu test et
*/

public class CANDİES {
    
    /* 
     You have n boxes, the i-th box contains a_i candies.
    You want to give one box to each of your n friends, but before giving them out you can eat (remove)
    some candies from any boxes — you cannot add candies.
    Your goal is that after you eat, every box must contain the same number of candies.
    Find the minimum total number of candies you need to eat to make all boxes equal
    input-> 3 5 2 4     output->5
    */

     
    public static void main(String[] args) {
        
            /*
            1)kutu sayısını al
            2)minimum ile diğer sayıların farklarını al (minimumu maxvalue diye ata ki girdiklerin daha küçük olabilsin)
            3)minimumu bulduran döngü aç onun içinde toplamı bulamazsın çünkü min her seferinde değişir o yüzden sum için ayrı döngü aç 
            dikkat ilk döngüdeki min tekrar lazım içte tanımlarsan gelmez o yüzden döngünün dışında bi dizi tanımlamalısın başta 
            böylece döngü içindekileri dizi[i] ye aktarırsın
            4)sum u yazdır
            */

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        //en küçüğü bulup diğerlerinin onnunla farklarını  bulup sonra da hepsini toplayacağım
        int min=Integer.MAX_VALUE;
        
        //döngünün içinde her bir aldığını dışarda tutabilmek için dizi kullan
        int dizi[]=new int[n];
        for(int i=0;i<n;i++){
            int sayi=sc.nextInt();
            dizi[i]=sayi;
            if(sayi<min){
                min=sayi;
            }
        }
        
        //ben toplamı yazdırıcam o yüzden toplam diye değişken ata (dizi elemanları ve min arası farkların toplamını tutması için)
        int sum=0;
        for(int j=0;j<n;j++){
            sum+=dizi[j]-min;
        }
        System.out.println(sum);
    }
    
}
