import java.util.Scanner;
public class Mirror {

    /**
     In the mystical land of Echo Valley, travelers must pass through the Mirror Gate.
    This magical mirror reflects any sequence of numbers in reverse order.
    A guardian hands you a list of numbers and asks you to show what the mirror would display.
    Your task:
    First, you will receive an integer N — the number of elements.
    Then you will receive N numbers. 1 <= N <= 10000.
    You must print the sequence backwards, exactly as the Mirror Gate would show it.
    
    Example Run 1
    Input
    5
    6 5 3 9 1
    Output
    1 9 3 5 6
     */
    public static void main(String[] args) {
        /*
        1)n al array[n]
        2)for(i=0;i<n;i++)
            array[i]=sc.next()
          for(i=n-1;i>=0;i--):
            sout(array[i])
        */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            array[i]=sc.nextInt();
        }
        for(int i=n-1;i>=0;i--){
            System.out.print(array[i]+" ");
        }
    }
    
}
