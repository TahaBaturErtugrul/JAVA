import java.util.Scanner;
public class BattleOfTwinArmies {

    /**
     Two armies, Army One and Army Two, stand on opposite sides of a battlefield.
    Each soldier has a strength value, and all soldiers from both armies are listed in a single line:
    The first half of the list belongs to Army One
    The second half belongs to Army Two
    Before the battle begins, the generals want to know which army has more elite soldiers.
    They define an elite soldier as anyone whose strength is greater than the overall average strength.
    Your tasks:
    Calculate the average strength of all soldiers.
    Count how many elite soldiers are in Army One.
    Count how many elite soldiers are in Army Two.
    Compare the results:
    If Army One has more elite soldiers → print "1 > 2"
    If Army Two has more elite soldiers → print "2 > 1"
    If they are equal → print "1 = 2"
    The generals rely on your report to decide which army holds the advantage.
    Input how many numbers of integer will be given N - 1 < N < 10000 an even number
    
    Example Run 1
    Input
    10
    0 9 8 2 5 7 6 3 1 4
    Output
    1 > 2
     */
    
    public static void main(String[] args) {
        /*
        1)list[n]
        2)sum=0
        for(i=0;i<n/2;i++):num=sc.next list[i] sum+=num
        avg1=sum/(n/2)
        sum=0
        for(i=n/2;i<n;i++)num=sc()  num=sc.next list[i] sum+=num
        avg2=sum/(n/2)
        3)elite1 elite2
        4)for(i=0;i<n/2;i++):
              if(dizi[i]>avg1) elite1++
          for(i=n/2;i<n;i++):
              if(dizi[i]>avg2) elite2++
        5)if(elite1>elite2)sout(1>2
          else if(elite1<elite2)sout(2>1
          else sout(1=2)
        */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        int sum=0;
        for(int i=0;i<n/2;i++){
            int num=sc.nextInt();
            array[i]=num;
            sum+=num;
        }
        int avg1=sum/(n/2);
        sum=0;
        for(int i=n/2;i<n;i++){
            int num=sc.nextInt();
            array[i]=num;
            sum+=num;
        }
        int avg2=sum/(n/2);
        int elite1=0,elite2=0;
        for(int i=0;i<n/2;i++){
            if(array[i]>avg1) elite1++;
        }
        for(int i=n/2;i<n;i++){
            if(array[i]>avg2) elite2++;
        }
        if(elite1>elite2)System.out.println("1>2");
        else if(elite1<elite2) System.out.println("2>1");
        else System.out.println("1=2");
    }
    
}
