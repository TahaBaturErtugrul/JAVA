import java.util.Scanner;
public class SortingSpell {

    /**
     In a digital library of ancient knowledge, a librarian receives magical scrolls containing sentences
    made up of words. Unfortunately, the words inside each scroll arrive in a random order, making the
    scrolls difficult to catalog and search.
    To organize the library, the librarian casts a sorting spell that rearranges the words in each sentence
    into alphabetical order.
    Your task is to help the librarian by writing a program that performs this spell automatically.
    🧾 Input
    A single line containing a sentence S The sentence consists of words separated by spaces Words may
    contain uppercase and lowercase English letters There is at least one word in the sentence
    ? Output
    Print each word of the sentence in alphabetical (lexicographical) order, with one word per line.
    
    Example Run 1
    Input
    Magic makes Libraries Powerful 
    Output
    libraries 
    magic 
    makes 
    powerful
     */
    
    public static void main(String[] args) {
        /*
        i = 0’dan son kelimeye kadar.
        j = i+1’den sona kadar.
        array[i].charAt(k) > array[j].charAt(k) ise:  Swap yap → temp=array[i]; array[i]=array[j]; array[j]=temp;
        Eğer küçükse → doğru sıradalar, yerlerine dokunma
        Eğer eşitse → sonraki harfe bak
        */
        
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        a=a.toLowerCase();
        String[] array=a.split(" ");
        
        for (int i=0; i<array.length-1; i++) {
            for (int j=i+1; j<array.length; j++) {
                int k = 0;
                boolean swap = false; // Swap yapılacak mı yapılmıycak mı kontrol et

                while (k < array[i].length() && k < array[j].length()) {
                    char ci = array[i].charAt(k);
                    char cj = array[j].charAt(k);

                    if (ci > cj) {
                        // swap yap ve çık
                        String temp = array[i];
                        array[i] = array[j];
                        array[j] = temp;
                        swap = true;
                        break;
                    } 
                    else if (ci < cj) {
                        swap = true; // cj büyük karşılaştırmayı kes ve çık
                        break;
                    }
                    k++;
                }

                // eğer "alp ,alpha" şeklinde biri birinin içinde geçiyosa küçük olanı başa al
                if (!swap && array[i].length() > array[j].length()) {
                    String temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }

    }    
}
