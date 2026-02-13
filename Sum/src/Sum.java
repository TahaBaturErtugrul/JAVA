import java.util.Scanner;

public class Sum {

    /**
     Four friends are going to play a game.
    One of them is going to say numbers defined numbers.
    Second will calculate the number of the positive numbers only.
    Third will calculate the number of negative numbers only
    Fourth is going to calculate sum of positives.
    Input:
    n - how many integers are going to be said, n is a positive number
    Then n integer will be given either positive or negative.
    Output:
    First Integer - Positive numbers count Second Integer - Negative numbers count Third Integer - Positive
    numbers sum
    Input
    5
    1 -2 3 4 -5
    Output
    3 2 8
     */
    
    public static void main(String[] args) {
        /*1)numara sayısını al
          2)pozitif ve negatif sayısını bulcaz sayaç lazım countp countn olsun 
            sum bulcaz döngü dışında sum atanmalı döngü içinde sayıları ekleriz
          3)döngü aç numara kadar sayı al
          4)sayı 0dan büyük mü ? countp++  ve sum+=sayı
          5)sayı 0 dan küçük mü? countn++
          6)countp countn ve sum bunları yazdır
        */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int countp=0;
        int countn=0;
        int sum=0;
        
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            if(num>0){
                countp++;
                sum+=num;
            }
            else if(num<0){
                countn++;
            }
        }
        System.out.print(countp + " ");
        System.out.print(countn + " ");
        System.out.print(sum + " ");
    }
    
}
