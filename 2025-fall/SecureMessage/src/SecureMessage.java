import java.util.Scanner;
public class SecureMessage {

    /**
     A software engineer working at a cybersecurity center is responsible for protecting user messages
    before they are shared outside the system.
    According to security rules, each word in a message must be partially hidden so that sensitive
    information cannot be fully read.
    The masking system works according to the following rules:
     Masking Rules
    🧾 Input
    For each word in the given sentence:
    The first 2 characters of the word must be shown
    Based on the length of the word:
    If the word length is 3, append 1 asterisk (*)
    If the word length is 4, append 2 asterisks (**)
    If the word length is 5 or more, append 3 asterisks (***)
    Words with 2 or fewer characters must remain unchanged
    Spaces between words must be preserved
    A single line containing a sentence S
    The sentence consists of one or more words separated by spaces
    Words contain only English letters
    ? Output
    Print the masked version of the sentence according to the rules above
    
    Example Run 1
    Input
    Java programming can be very enjoyable 
    Output
    Ja** pr*** ca* be ve** en***
     */
    public static void main(String[] args) {
        /*
        1)str al 
        2)array=a.split(" ")
        3)for(i=0;i<array.length;i++):
            count=0
            sout(array[i].charAt(0))
            sout(array[i].charAt(1))
            for(j=2;j<array[i].length;j++):
                count++
            if(count<3):
                for(k=0;k<count;k++):
                    sout("*")
            else:
                sout("***")
        */
        
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        
        // split(" ") → Boşluğu ayırıcı kabul eder, arka arkaya boşluklar varsa bunları boş string ("") olarak array’e atar.
        String array[]=a.split(" ");
        for(int i=0;i<array.length;i++){
            int count=0;                
            for(int j=0;j<array[i].length();j++){
                count++;
            }
            
            if(count==0)System.out.print(" ");
            else if(count==1)System.out.print(array[i].charAt(0));
            else {
                System.out.print(array[i].charAt(0));
                System.out.print(array[i].charAt(1));
            }
            
            if(count==3)System.out.print("*");
            else if(count==4)System.out.print("**");
            else if(count>=5)System.out.print("***");
                
            System.out.print(" ");
        }
    }
    
}
