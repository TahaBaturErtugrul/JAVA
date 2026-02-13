import java.util.Scanner;
public class LibraryOfRunes {

    /**
     In the ancient Library of Hidden Runes, scholars keep a list of N magical runes, each represented by a number.
    A young apprentice wants to know whether certain runes exist in the libraryʼs collection.
    You will be given:
    An integer N — the number of runes stored.
    An integer Q — the number of runes the apprentice wants to check.
    A list of N numbers representing the runes in the library.
    Then Q separate numbers, each asking: “Is this rune in the library?” For each query rune, your task is
    to print: "YES" if the rune exists in the library "NO" if it does not
    Write a Java program that performs this search.
    The first line contains two integer N,Q (1 ≤ N,Q ≤ 10000).
     
    Example Run 1
    Input
    7 3
    2 4 6 0 9 8 5
    2
    3
    5
    Output
    YES 
    NO 
    YES
     */
    public static void main(String[] args) {
        /*
        1)n gir array[n]
        2)q gir array2[q]
        3)for(i=0;i<n;i++):
            array[i]=sc.next()
          for(i=0;i<n;i++):
            array2[i]=sc.next()
          for(j=0;j<q;j++):    
            boolean a=false
            for(i=0;i<n;i++):
              if(array[i]==array2[j]):
                sout(yes)
                a=true
                break
              else:
                a=false
            if(a=false):sout(no)                  
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(),q=sc.nextInt();
        int array[]=new int[n];
        int array2[]=new int[q];
        for(int i=0;i<n;i++){
            array[i]=sc.nextInt();
        }
        for(int i=0;i<q;i++){
            array2[i]=sc.nextInt();
        }
        
        for(int j=0;j<q;j++){    
            boolean a=false;
            for(int i=0;i<n;i++){
                if(array[i]==array2[j]){
                    a=true;
                    break;
                }          
            }             
            if(a==false){
                System.out.println("NO");
            }
            else{
                System.out.println("YES");
            }
        }                    
    }   
}
