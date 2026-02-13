import java.util.Scanner;
public class GalacticObservation {

    /**
     In the year 2479, humanity launches the Astraeus Deep-Space Probe to explore distant star systems.
    During its mission, Astraeus encounters a mysterious energy field grid floating in space — a
    rectangular formation of glowing cosmic particles arranged in perfect rows and columns.
    Each cell in this grid emits a unique energy reading, and scientists on Earth desperately want to
    analyze the pattern. But there is a challenge:
    Astraeus must follow a strict scanning route to avoid disturbing the unstable cosmic field.
    The probeʼs scanning drone moves in a very specific way:
    . It begins at the top-left corner of the grid.
    . It travels straight to the right, reading each energy cell.
    . At the edge, it turns and moves downward.
    . Then it moves left across the bottom of the unscanned region.
    . Then it moves upward, along the left side of the region.
    . It continues shrinking the scanning boundary inward, looping around in this spiral path, until
    every cosmic energy cell has been recorded exactly once.
    First line: two integers n and m — the number of rows and columns of the cosmic grid.
    Following n lines: each containing m integers representing energy readings.
    Output
    Print all the energy readings in the spiral scan order followed by the probe.
    Example Run 1
    Input
    3 3
    1 2 3
    8 9 4
    7 6 5
    Output
    1
    2
    3
    4
    5
    6
    7
    8
    9
     */
    
    public static void main(String[] args) {
        /*
        1)n ve m al array[n][m]
        2)4 köşeye bak ve güncelle
            left=0
            right=m-1
            up  =0
            down=n-1
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int array[][]=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                array[i][j]=sc.nextInt();
            }
        }
        int left=0;
        int right=m-1;
        int top=0;
        int bottom=n-1;
        while(left<=right&&top<=bottom){
            for(int i=left;i<=right;i++){
                System.out.println(array[top][i]);
            }
            top++;
            for(int j=top;j<=bottom;j++){
                System.out.println(array[j][right]);
            }
            right--;
            
            //right ile oynandığı için bidaha kontrol et
            if(left<=right){
                for(int i=right;i>=left;i--){
                    System.out.println(array[bottom][i]);
                }
                bottom--;
            }
            
            //top ile oynandığı için bidaha kontrol et
            if(top<=bottom){
                for(int j=bottom;j>=top;j--){
                    System.out.println(array[j][left]);
                }
                left++;
            }    
        }         
    }
    
}
