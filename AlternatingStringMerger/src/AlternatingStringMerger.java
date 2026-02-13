import java.util.Scanner;

public class AlternatingStringMerger {

    /**
     Given two strings, str1 and str2, create a new string by alternating 
    characters:
     • the first character of str1 followed by the first character of str2, 
    the second character of str1 followed by the second character 
    of str2, and so on. 
     • If one string is shorter, append the remaining characters from 
    the longer string.
     Example:
     “abc” + “xyz” => “axbycz”
     “Hi” + “CENG101” => “HCiENG101”
     */
    public static void main(String[] args) {
        /*
        1)str1 ve str2 al
        2)i den min uzunluğa kadar
        4)Sout (a.charat(i)+b.charat(i))
        5)min den maxa kadar charat
        */
        
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        String str2=sc.nextLine();
        int min=0;
        int max=0;
        String strmax;
        if(str1.length()<str2.length()){
            min=str1.length();
            max=str2.length();
            strmax=str2;
        }
        else{
            min=str2.length();
            max=str1.length();
            strmax=str1;
        }
        
        for(int i=0;i<min;i++){
            System.out.print(str1.charAt(i));
            System.out.print(str2.charAt(i));
        }
        for(int j=min;j<max;j++){
            System.out.print(strmax.charAt(j));
        }

    }
    
}
