import java.util.Scanner;
public class TicketFormatter {

    /**
     A travel agency issues flight tickets automatically based on passenger information entered by
    different employees. Because the data is typed quickly, passenger names and destination
    descriptions often have inconsistent capitalization, making the tickets look unprofessional.
    Before a ticket is printed, the agency runs a formatting program that ensures all text follows a
    standard style:
    Each word must begin with a capital letter, and all remaining letters of the word must be
    lowercase.
    Your task is to write a program that formats a given line of text according to this rule.
    A single line containing a sentence S The sentence consists of one or more words separated by spaces
    Words contain only English alphabet characters
    ? Output
    Print the formatted sentence where: The first character of every word is uppercase The remaining
    characters of each word are lowercase
    
    Example Run 1
    Input
    loNDON newYORK PARIS 
    Output
    London Newyork Paris
     */
    public static void main(String[] args) {
        /**/
        
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        a=a.trim();
        a=a.toLowerCase();
        String array[]=a.split(" ");
        for(int i=0;i<array.length;i++){
            // stringlerde eşitlik için equals() kullanmalısın
            if(array[i].equals(""))System.out.print(" ");
            
            /* toUpperCase   toLowerCase  --> string'i büyük veya küçük hale çevirir  
              Character.toUpperCase   Character.toLowerCase --> char'ı büyük veya küçük hale çevirir
            */
            System.out.print(Character.toUpperCase(array[i].charAt(0)));
            for(int j=1;j<array[i].length();j++) System.out.print(Character.toLowerCase(array[i].charAt(j)));
            
            System.out.print(" ");
        }    
    }
    
}
