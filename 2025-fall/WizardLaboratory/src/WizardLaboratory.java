import java.util.Scanner;
public class WizardLaboratory {

    /**
     In the Grand Wizardʼs Laboratory, there is a row of N magical potions, each with a number indicating its strength.
    The wizard performs a special transmutation ritual along the row:
    Even-position potions (0, 2, 4, …):
    He multiplies the potionʼs strength by the strength of the next potion.
    If itʼs the last potion, the ritual stops.
    Odd-position potions (1, 3, 5, …):
    He divides the potionʼs strength by the previous potionʼs strength.
    If the previous potionʼs strength is zero, the potion remains unchanged to avoid an explosion.
     
    After completing the ritual, the wizard examines the row and records the final strengths of all potions.
    Your task is to simulate this ritual and print the resulting potion strengths.
    Example Run 1
    Input
    5
    1 2 3 4 5
    Output
    2 1 12 0 5
     */
    public static void main(String[] args) {
        /*
        1 2 3 4 5 
        1*2  ...
        2 2/2 ...
        2  1  3*4  ...
        2  1   12 4/12 ...
        2  1   12  0   5 ...
        
        1)n al array[n] 
        2)for(i=0;i<n;i++):
            array[i]=sc.next()
        3)for(i=0;i<n;i++):
            if(i%2==0):
                array[i]*=array[i+1]
            else:
                if(array[i-1]=0): array[i]=array[i]
                else: array[i}=array[i]/array[i-1]
        4)sout
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            array[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(i%2==0){
                if(i==n-1){
                    break;
                }
                array[i]*=array[i+1];   
            }
            else{
                if(array[i-1]==0) {
                    array[i]=array[i];
                }    
                else{
                    array[i]=array[i]/array[i-1];
                }    
            }
        } 
        for(int i=0;i<n;i++){
            System.out.print(array[i]+" ");
        }   
        
    }
}
