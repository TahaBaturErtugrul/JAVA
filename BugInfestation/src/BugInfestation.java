import java.util.Scanner;
public class BugInfestation {

    /**
     Given
    • Volume a roach: 0.002 cubic feet
    • Starting roach population
    • Rate of increase: 95%/week
    • Volume of a house
     Find
    • Number of weeks to exceed the capacity of the house
    • Number and volume of roaches
     */
    public static void main(String[] args) {
        /*
        1)başlangıç al ,ev kapasitesi al
        2)int n=0
        3)i=1 den başla saydır n++ start*=1.95 if(start*0.002>house) bitir
        4)sout(n) sout(start) sout(start*0.002) 
        */
        
        Scanner sc=new Scanner(System.in);
        //sc.next 'e de double demeyi unutma
        double start=sc.nextDouble(); 
        double house=sc.nextDouble(); 
        int n=0;
        while(start*0.002<=house){
            n++;
            start*=1.95;
        }
        System.out.println(n);
        System.out.println(start);
        System.out.println(start*0.002);
        
    }
    
}
