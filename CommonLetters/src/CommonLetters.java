import java.util.Scanner;

public class CommonLetters {
    
    /** You will first enter a number N. Then you will enter N words (strings). 
      Task: Find the letters that appear in all of the N words. 
      Print these letters in alphabetical order, with each letter appearing only once. 
      If there are no common letters, print an empty string. 
      
      Example 1 
      Input: 3 sister cable calendar 
      Output: (empty string) 
      
      Example 2 
      Input: 3 hello yellow mellow 
      Output: elo 
      
      Example 3 
      Input: 3 Java Vaka Kavak 
      Output: av 
      
      Example 4 
      Input: 3 cat dog fish 
      Output: (empty string) */
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        String arr[]=new String[num];
        for(int i=0;i<num;i++){
            arr[i]=sc.next();
        }
        
        String q="";
        for(int a=0;a<arr[0].length();a++){            
            boolean y=true;
            for(int i=1;i<num;i++){
                boolean x=false;
                for(int j=0;j<arr[i].length();j++){
                    if(arr[0].charAt(a)==arr[i].charAt(j)){
                        //birisinde ortak var
                        x=true;
                        break;
                    }
                }
                if(!x) {
                    //birisinde ortak yoksa ,diğerlerine bakma geç
                    y=false;
                    break;
                }
            }
            //hepsinde de ortaksa q stingimize ekle
            if(y)q+=(arr[0].charAt(a));
        }
        
        //stringde bi charı başka bi chara atayıp yer değiştiremezsin, diziye çevirip charları eleman olarak yer değiştir
        char res[]=q.toCharArray();
        
        for(int i=0;i<res.length-1;i++){
            for(int j=i+1;j<res.length;j++){
                if(res[i]>res[j]){
                    char temp=res[i];
                    res[i]=res[j];
                    res[j]=temp;
                }
            }         
        }        
        
        
        for(int i=0;i<res.length-1;i++){
            boolean z=true;
            for(int j=i+1;j<res.length;j++){
                if(res[i]==res[j]){
                    //en sağda kalan elemana gelene kadar yazdırma, gelince tek kez yazdırmış ol
                    z=false;
                }
            }
            if(z) {
                System.out.print(res[i]); 
            }            
        }
        
        //hiç ortak yoksa hata verir , o yüzden onu hariç tut
        if(res.length!=0){
            //sonuncuyu öncekinde yazdıramadığımız için burda yazdıralım
            char c=res[res.length-1];
            System.out.print(c);
        }
    }
}
