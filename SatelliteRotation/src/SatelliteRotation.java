import java.util.Scanner;
public class SatelliteRotation {

    /**
     * You are given n satellites. Each satellite initially points to direction 0 (North). You will then perform m rotations.
    Each rotation is given as an integer:
    +1 means rotate 90° to the right
    -1 means rotate 90° to the left
    After each rotation, update the directions of all satellites in the array newSatellites[].
    Print the array after every rotation.
    Directions are represented by numbers:
    0 = North
    1 = East
    2 = South
    3 = West

    Since directions wrap around every 360°, you must use mod 4 arithmetic.

    Example 1
    Input:
    2 3
    1 1 -1

    Output:
    1 1
    2 2
    1 1
    
    Example 2
    Input:
    1 4
    1 1 1 1

    Output:
    1
    2
    3
    0
     */
    
    /*  
    ! algoritma !
      0 1 2 3
     2  arr 2
     1 arr 1 
       arr 0
     -1 arr[3]
     -2 arr 2
     -3 arr 1
     -4 arr 0
     -5 mod -1 arr 3   
      */
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int sum=0;
        int array[]=new int[m];
        
        for(int i=0;i<m;i++){
            int a=sc.nextInt();
            sum+=a;
            if(sum>=0){
                if(sum%4==0)array[i]=0;
                if(sum%4==1)array[i]=1;
                if(sum%4==2)array[i]=2;
                if(sum%4==3)array[i]=3;          
            }
            else{
                if(sum%4==-1)array[i]=3;
                if(sum%4==-2)array[i]=2;
                if(sum%4==-3)array[i]=1;
                if(sum%4==0)array[i]=0;               
            }
        }
        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(array[i]+" ");
            }
            System.out.println();
        }
    }
    
}
