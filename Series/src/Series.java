import java.util.Scanner;

public class Series {

    /**
     Three students are playing a game when they are bored.
    According to the game rule each student is choosing a number.
    First number is defining the starting point
    Second number is defining the ending point
    Third number is defining the increment amount
    They need to print each number from starting to end (both included) by the increasing the number
    with increment amount
    a - starting number b - ending number c - increment amount
    Output
    Each number from starting number to end number incremented by c all time.
    Example Run 1
    Input
    70 872 99
    Output
    70
    169
    268
    367
    466
    565
    664
    763
    862
     */
    
    public static void main(String[] args) {
        /* 1)başlangıç ,bitiş ve artış numarasını al
           2)döngü aç başlangıcı yazdır,başlangıca artışı ekle değiştir 
           3)bitişe ulaşınca döngüden çık
        */
        
        
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        int finish=sc.nextInt();
        int inc=sc.nextInt();

        while(start<=finish){
            System.out.println(start);
            start+=inc;
        }
    }

}
