import java.util.Scanner;
public class Scouting {

    /**
     In a regional tournament, every team submits a detailed performance table showing how each of its
    players performed in their assigned positions.
    You receive this table as a grid of numbers: Each row represents a team. Each column represents a
    specific position (e.g., goalkeeper, defender, striker).
    Scouting teams are curious about a special kind of players:
    If a player who is considered the weakest performer within their own team, yet somehow turns
    out to be the strongest competitor in that same position across all teams.
    Itʼs a rare and impressive contradiction:
    the “weak link” of a team who is also the top performer of their role in the entire league.
    Your task is to scan the performance table and identify all such players.
    
    Input
    Team length
    Position length
    Powers of the players
    Output
    Special player power
    Team index (starts from 0)
    Position index (starts from 0)
    
    Example Run 1
    Input
    10 12
    35 58 35 31 73 57 28 89 2 6 11 73  
    72 19 64 47 57 54 16 21 45 30 18 69  
    92 26 60 25 76 36 42 100 24 59 1 80  
    70 97 10 96 48 72 14 44 75 83 50 95  
    5 6 24 89 48 40 44 7 20 46 33 89  
    42 60 60 10 16 42 60 23 76 26 9 74  
    8 34 66 1 69 42 13 72 29 51 34 100  
    83 49 25 70 45 83 42 52 88 66 83 19  
    1 77 67 27 37 16 29 11 47 43 53 48  
    85 71 68 90 64 96 63 78 98 74 73 95  
    Output
    63 9 6
     */
    
    public static void main(String[] args) {
        /*
        1)row col al  , array[row][col]->girdi gir
        2)satırın en küçüğü sütunun en büyüğü ise yazdır
        */
        
        Scanner sc=new Scanner(System.in);
        int row=sc.nextInt(), col=sc.nextInt();
        int array[][]=new int[row][col];
        
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                array[i][j]=sc.nextInt();
            }
        }
        
        for(int i=0;i<row;i++){
            int min=Integer.MAX_VALUE;
            int minindex=0;
            int big=-1;            
            for(int j=0;j<col;j++){
                if(array[i][j]<min){
                    min=array[i][j];
                    minindex=j;
                }
            }  
            for(int k=0;k<row;k++){
                if(array[k][minindex]>big){
                    big=array[k][minindex];
                }
            }
            if(big==min){
                System.out.print(big +" "+ i+" "+minindex);
            }
        }
    }
    
}
