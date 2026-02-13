import java.util.Scanner;

public class CountHi {

    /**
     Write a program that takes a string input 
    from the console and counts how many
    times the substring 'hi' appears.
     */
    public static void main(String[] args) {
        /*
        1)girdi al
        2)count=0
        3)girdi charat(i)==h ve charat(i+1)=i ise count++
        4)count yaz
        */
        
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        int count=0;
        for(int i=0;i<a.length()-1;i++){
            if(a.charAt(i)=='h' && a.charAt(i+1)=='i'){
                count++;
            }
        }
        System.out.println(count);
    }
    
}
