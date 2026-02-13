import java.util.Scanner;
public class MountainScouts {

    /**
    In the world of Gridland, the terrain is mapped as a rectangular grid.
    Each cell in this grid represents the altitude of that specific spot on the land.
    Explorers from the Mountain Scouts Guild are tasked with identifying all the high points—places
    where a scout standing on that cell is higher than everyone directly to the north, south, east, and west.
    Your expedition team has been given a top–down altitude map of the region.
    Your goal is to help the scouts pinpoint every high point, defined as:
    A location whose altitude is strictly higher than the altitude of each of its directly adjacent
    neighbors (up, down, left, right), when those neighbors exist.
    You will be given the dimensions of the grid and then the altitude values.
    Using this map, determine:
    How many local summits exist in the region
    The positions of all such summits in the grid (as row and column indices)
    Return the count and the list of coordinates where local peaks occur.
    First line: two integers n and m — the number of rows and columns.
    Following n lines: each containing m integers representing altitude readings.
    Output
    Print how many high points we have and all the high points coordinates
    
    Example Run 1
    Input
    9 9
    26 16 33 70 48 38 65 73 35  
    12 40 45 91 89 21 55 18 85  
    49 24 59 65 38 20 20 56 68  
    20 28 71 26 33 27 80 95 33  
    88 28 66 34 90 91 32 48 19  
    34 29 36 79 33 48 97 44 83  
    30 74 16 59 11 53 48 37 34  
    23 88 61 67 93 86 41 51 70  
    97 89 15 93 37 72 81 80 31  
    Output
    7
    91 1 3
    71 3 2
    95 3 7
    91 4 5
    79 5 3
    97 5 6
    93 7 4
     */
    public static void main(String[] args) {
        
        /*
          4 komşusu olmayanı atla ->row0 ve len-1 col0 ve len-1  atla
          
          for(i=1 i<len-1 i++):
            for(j=1 j<len-1 j++):
                if(arr[i][j]>arr[i+1][j], arr[i][j]>arr[i-1][j] , [j]arr[i][j]>arr[i][j+1] , arr[i][j]>arr[i][j-1])
                    count++
          sout(count)
          for(i=1 i<len-1 i++):
            for(j=1 j<len-1 j++):
                if(arr[i][j]>arr[i+1][j], arr[i][j]>arr[i-1][j] , [j]arr[i][j]>arr[i][j+1] , arr[i][j]>arr[i][j-1])
                    sout(arr[i][j] i j)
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
        
        int count=0;
        for(int i=1;i<row-1;i++){
            for(int j=1;j<col-1;j++){
                if(arr[i][j]>arr[i+1][j]&& arr[i][j]>arr[i-1][j] && arr[i][j]>arr[i][j+1] && arr[i][j]>arr[i][j-1]){
                    count++;
                }
            }    
        }
        System.out.println(count);
        
        for(int i=1;i<row-1;i++){
            for(int j=1;j<col-1;j++){
                if(arr[i][j]>arr[i+1][j]&& arr[i][j]>arr[i-1][j] && arr[i][j]>arr[i][j+1] && arr[i][j]>arr[i][j-1]){
                    System.out.println(arr[i][j] + " " + i +" "+j);
                }
            }    
        }        
    }
}
