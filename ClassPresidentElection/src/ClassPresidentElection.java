import java.util.Scanner;
public class ClassPresidentElection {

    /**
     In a classroom, N students are voting for the class president.
    There are 5 candidates, numbered from 1 to 5. Your task:
    Read the number of students, N, and their votes.
    Count how many votes each candidate received.
    Print the results in the following format:
    CandidateNumber : VoteCount 
    
    Example Run 1
    Input
    10
    1 2 1 5 3 2 4 1 5 3
    Output
    1 : 3
    2 : 2
    3 : 2
    4 : 1
    5 : 2
     */
    public static void main(String[] args) {
        /*
        1)n al
        2)c1 c2 c3 c4 c5=0
        3)1 den nye num  al
        4)num=1 c1++ num=2 c2++ ...
        5)sout("1:"+c1)sout("2:"+c2) ...
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int c1=0,c2=0,c3=0,c4=0,c5=0;
        for(int i=1;i<=n;i++){
            int num=sc.nextInt();
            if(num==1) c1++;
            else if(num==2) c2++;
            else if(num==3) c3++;
            else if(num==4) c4++;
            else if(num==5) c5++;
        }
        System.out.println("1 : "+c1);
        System.out.println("2 : "+c2);
        System.out.println("3 : "+c3);
        System.out.println("4 : "+c4);
        System.out.println("5 : "+c5);
    }
    
}
