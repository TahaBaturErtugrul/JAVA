import java.util.Scanner;
public class MaximumSumPath {

    /**
     By starting at the top of the triangle below and moving to adjacent numbers on the row below, the maximum total from top to bottom is 23.

            3
          7   4
        2   4   6
      8   5   9   3
       
    That is, 3 + 7 + 4 + 9 = 23.

    You are going to get an integer number from the user which shows how many rows the triangle has, 
    and then for each row you are going to get n integer numbers (n = row number). 
    You need to start from the first value and make a selection between adjacent elements in the next row, choosing the maximum number, and then continue the path from that value.
    
    Input
    The first line contains one integer, n (how many rows you have) (1 ≤ n ≤ 1000). For row 1 you are going to get 1 number, for row 2 you are going to get 2 numbers, and so on.
    Output
    Print a number – the sum of the maximum path.
     */
    public static void main(String[] args) {
        /*
        1)rows al
        2)sum ata 1.yi koy diğerlerini de sonra
        3)1.de index=0  
        3)2. satırdan başlayıp num ları al
        4)index veya 1 fazlasına bakıcak o ikisinden büyüğü suma eklencek ve indexi diğer satırda kullanılacak
        5)sum u yaz
        
        rows=sc.next()
        sum=sc.next()
        index=0
        for(i=2;i<=rows;i++):
          tempindex=index
          for(j=0;j<i;j++):
              num=sc.next()
              big=-1
              if(j=index||j=index+1):
                  if(num>big):
                      big=num
                      tempindex=j
          index=tempindex
          sum+=big 
        sout(sum)
        */
    
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int sum=sc.nextInt();
        int index=0;
        for(int i=2;i<=rows;i++){
            int tempindex=index;
            int big=Integer.MIN_VALUE;            
            for(int j=0;j<i;j++){
                int num=sc.nextInt();
                if(j==index||j==index+1){
                    if(num>big){
                        big=num;
                        tempindex=j;
                        //if deki indexi etkilememesi için temp index kullan
                    }
                }
            }
            index=tempindex;
            sum+=big ;
        }
        System.out.println(sum);

    }
    
}
