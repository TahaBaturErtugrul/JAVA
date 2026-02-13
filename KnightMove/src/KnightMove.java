import java.util.Scanner;
public class KnightMove {

    /**
     You are given an 8×8 chessboard where each cell contains one of the following values:
        0 → empty square 
        1 → friendly piece 
        2 → enemy piece 
        3 → moving knight position 
    Additionally, the position of a knight is provided (row and column indices, each between 0 and 7).
    Write a program that determines all valid squares the knight can move to.
    A move is valid if:
    The destination square is inside the 8×8 board.
    The knight does not land on a friendly piece (value 1).
    The knight may land on empty squares (0) or enemy pieces (2).
    Your program should output all reachable squares as row–column pairs.
    Chess board size
    Chess board content
    Knight position
    Output
    Possible Valid Knight Moves Coordinates
    Example Run 1
    Input
    8 8
    0 0 0 0 0 2 1 2  
    0 1 0 0 0 0 1 1  
    2 2 1 0 0 2 0 2  
    1 2 1 1 0 2 1 0  
    2 0 2 2 1 2 2 1  
    2 1 1 1 1 1 0 0  
    1 0 1 2 1 0 1 0  
    1 0 0 2 2 3 1 2  
    7 5
    Output
    5 6
    6 3
    6 7
     */
    public static void main(String[] args) {
        /*
        max 8 durum
        
        x y al
        hamleler aralıkta mı ve 0 ve 2 ise al
        x+2 y-1
        x-2 y-1
        x+2 y+1
        x-2 y+1
        x+1 y-2
        x-1 y-2
        x+1 y+2
        x-1 y+2
        
        */
        
        Scanner sc=new Scanner(System.in);
        int row=sc.nextInt();
        int col=sc.nextInt();
        int arr[][]=new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        
        int x=sc.nextInt();
        int y=sc.nextInt();
        //tek tek her hamle aralıkta mı diye kontrol etmemek için , gidebileceği konumları diziye yaz ki döngüyle halledebilesin
        int moves[][]={
            {x+2 ,y-1},
            {x-2 ,y-1},
            {x+2 ,y+1},
            {x-2 ,y+1},
            {x+1 ,y-2},
            {x-1 ,y-2},
            {x+1 ,y+2},
            {x-1 ,y+2 }      
        };
        
        for(int i=0;i<8;i++){
            if(moves[i][0]<row && moves[i][0]>=0 && moves[i][1]<col && moves[i][1]>=0){
                if(arr[moves[i][0]] [moves[i][1]]!=1) System.out.println(moves[i][0] + " "+  moves[i][1]);                    
            }
        
        }        

    }
    
}
