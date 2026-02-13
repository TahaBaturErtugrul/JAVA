import java.util.Scanner;
public class LongestZero {

    /**
      You are going to get an integer number N from the user and then you are going to get N more integer
    numbers. You need to find the longest series of consecutive zero (0). Longest serie means the
    manximum number of consecutive zero that the serie has.
    Input:
    The first line contains one integer, n (1 ≤ n ≤ 10000). Then you are going to get n numbers
    Output:
    Print a number — maximum series of digits.
    
    Example Run 1
    Input:
    7
    1 0 1 0 0 2 5
    Output:
    2
     */
    public static void main(String[] args) {
        /*
        10034000800
        1)n al
        2)count=0
        3)max=0
        4)for(0;i<n;i++):
            num.sc()
            if(num=0)
                count++
                if(count>max):max=count
            else
                count=0    
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0,max=0;
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            if(num==0){
                count++;
                if(count>max){
                    max=count;
                }
            }
            else{
                count=0;
            }
        }
        System.out.println(max);

    }
    
}
