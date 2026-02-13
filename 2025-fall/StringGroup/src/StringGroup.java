import java.util.Scanner;
public class StringGroup {

    /**
       Count the number of groups in the given string. A group is defined as a sequence of consecutive identical characters of length ≥ 2.

        Input:
        A single line containing a string.

        Output:
        Print a single integer – the number of groups found.

        Example Run 1

        Input
        abcd
        Output
        0
        
        Example Run 2

        Input
        aabbd
        Output
        2
        
        Example Run 3
        Input
        dddddddab
        Output
        1
     */
    public static void main(String[] args) {
        /*
        aaabbcdd
        1)string al
        2)count=0
        3)samechr=false
        4)aynı gruptaysa sayacı 1kez çalıştır durdur gruptan çıkıp sonra aynı grup olunca tekrar çalışmasını sağla
        5)count yaz
        
        count=0
        same=false
        for(i=0;i<s.length;i++):
            if(s.charat(i)==s.charat(i+1):
                if(same=false):
                    count++
                    same=true
            else:
                same=false        
        */
        
        
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int count=0;
        boolean same=false;
        
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)==str.charAt(i+1)){
                if(same==false){
                    count++;
                    same=true;
                }
            }    
            else{
                same=false;
            }
        }
        System.out.println(count);
    }
    
}
