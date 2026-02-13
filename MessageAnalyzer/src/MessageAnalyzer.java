import java.util.Scanner;
public class MessageAnalyzer {

    /**
    In an ancient digital archive, a data archivist is responsible for analyzing incoming text messages sent
    by different systems. Each message may contain letters, numbers, spaces, and special symbols, and
    the archivist must categorize every character to store metadata about the message.
    Each message is analyzed according to the following rules:
    Vowels are the English letters: a, e, i, o, u (both uppercase and lowercase)
    Consonants are all other English alphabet letters
    Digits are characters from 0 to 9
    Other characters include spaces, punctuation marks, and special symbols
    Your task is to help the archivist by writing a program that analyzes a given message and reports how
    many characters belong to each category.
    A single line containing a string S The string may contain uppercase letters, lowercase letters, digits,
    spaces, and special characters The length of the string is at least 1
    ? Output
    Print four lines showing the count of:
    Vowels
    Consonants
    Digits
    Other characters
    
    Example Run 1
    Input
    Hello World! 12
    Output
    3
    7
    2
    3
     */
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        a=a.toLowerCase();
        char vowels[]={'a','e','i','u','o'};
        char digits[]={'0','1','2','3','4','5','6','7','8','9'};
        
        int countv=0;
        int countc=0;
        int countd=0;
        int counto=0;
        for(int i=0;i<a.length();i++){
            char c=a.charAt(i);
            boolean digit=false;
            boolean vowel=false;
            
            for(int j=0;j<vowels.length;j++){
                if(c==vowels[j]){
                    countv++;
                    vowel=true;
                }
            }    
            if(!vowel){
                for(int j=0;j<digits.length;j++){
                if(c==digits[j]){
                    countd++;
                    digit=true;
                }            
            }
            if(!digit&&!vowel){
                if(c>='a'&&c<='z'){
                    countc++;
                }
                else{
                    counto++;
                }
            }}          
        }
        System.out.println(countv);
        System.out.println(countc);
        System.out.println(countd);
        System.out.println(counto);
    }
    
}
