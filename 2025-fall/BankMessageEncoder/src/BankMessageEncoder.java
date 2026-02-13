 import java.util.Scanner;
public class BankMessageEncoder {

    /**
    A bank uses an internal messaging system to securely transfer information between vaults, ATMs,
    and security terminals. Since these messages may contain both text and numbers, they must be
    encrypted before transmission.
    Your task is to implement this encryption system.
    ? How the Shifting Works
    You are given a message S and an integer shift value K.
    For each character in the message, apply the following rules:
    Lowercase Letters (a–z)
    Shift the letter K positions forward in the alphabet
    If the shift goes past 'z', continue again from 'a'
    Example (K = 3):
    x → a
    y → b
    z → c
    Uppercase Letters (A–Z)
    Shift the letter K positions forward in the alphabet
    If the shift goes past 'Z', continue again from 'A'
    Example (K = 2):
    Y → A A → C
    Digits (0–9)
    Shift the digit K positions forward
    If the shift goes past '9', continue again from '0'
    Example (K = 4):
    7 → 1
    8 → 2
    1 → 5
    Other Characters
    Spaces, punctuation marks, and symbols do not change
    🧾 Input
    A single line containing the message S
    A second line containing an integer K representing the shift value
    ? Output
    Print the encrypted message after applying the shifting rules
    
    Example Run 1
    Input
    Vault42 Access-Granted 
    3
    Output
    Ydxow75 Dffhvv-Judqwhg
     */
    
    public static void main(String[] args) {
        /*
        1)str al ,k al
        2)digit(1234567890}
        3)for(i=0;i<str.length;i++){
            c=str.chatAt(i)
            if(c>'a'&&c<'z'):
          }
        */
        
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        int k=sc.nextInt();
        
        for(int i=0;i<a.length();i++){
            char c=a.charAt(i);
            
            if(c>='0'&&c<='9'){
                System.out.print((char)('0'+(c-'0'+k)%10));
            }        
            
            // a nın decimal degeri =  97   , z nin decimal degeri =  122  diğer harfler de bu sayılar arasında 
            else if(c>='a'&&c<='z'){
                //string+int-> string  ,  char+int ->int 
                //sayısal değerleri bulup oyna sonra chara çevir
                System.out.print((char)('a'+(c-'a'+k)%26));
                /* c-'a' diyerek sayı farkını bulduk +k diyerek arttırma yaptık sonra %26 diyerek aşma durumunda başa döndürdük 
                   burdan gelen sayısal fark aralığını 'a' nın decimal değerine ekledik ve chara çevirip shift hali elde ettik   
                */
            }
            
            else if(c>='A'&&c<='Z'){
                System.out.print((char)('A'+(c-'A'+k)%26));
            }
            
            else System.out.print(c);  
            //diğer noktalama işaretleri ve boşluklar için onları direk yazdırdık
        }
    }
    
}
