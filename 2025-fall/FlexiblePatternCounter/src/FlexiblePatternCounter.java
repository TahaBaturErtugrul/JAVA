import java.util.Scanner;

public class FlexiblePatternCounter {

    /**
     Count the occurrences of the string "abcd" in 
    the given input, allowing for any letter to 
    replace 'c'. Thus, both "abed" and "abxd" 
    should be included in the count.
     */
    public static void main(String[] args) {
        /*
        1)string al
        2)count=0
        3)döngü
        4)abxd ise x=a b c d e... olabilir count++ 
        5)count yaz
        */
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int count=0;
        
        for(int i=0;i<str.length()-3;i++){
            //i sondan 4. olduğunda i+3 sonuncuya gelir i sondan 3.olamaz o yüzden length yerine length-3 diye daraltabilirsin
            if(str.charAt(i)=='a'&&str.charAt(i+1)=='b'&&str.charAt(i+3)=='d'){
                count++;
            }
        }
        System.out.println(count);
        
    }
    
}
