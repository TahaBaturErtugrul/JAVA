import java.util.Scanner;
public class ChoosingStudents {

    /**
      The Ankara Yıldırım Beyazıt University has n students. For each student you know the number of
        times he/she has participated in an event. According to the AYBU rules, each student can participate
        an event at most 5 times.
        The head of the computer engineering department is recently gathering teams to participate for
        different events. Each team must consist of exactly three students, at that, any student cannot be a
        member of two or more teams. What maximum number of teams can the head of department make if
        they wants each team to participate in an event with the same members at least k times?
        The first line contains two integers, n and k (1 ≤ n ≤ 2000; 1 ≤ k ≤ 5). The next line contains n integers: y1, 
        y2, ..., yn (0 ≤ yi ≤ 5), where yi shows the number of times the i-th student participated in an event.
        Output
        Print a single number — the answer to the problem.
        Example Run 1
        Input
        5 2
        0 4 5 1 0
        Output
        1
         Example Run 2
        Input
        6 4
        0 1 2 3 4 5
        Output
        0
        Example Run 3
        Input
        6 5
        0 0 0 0 0 0
        Output
        2
     */
    
    public static void main(String[] args) {
        /*
        her öğr max 5kez event ,her takım 3 öğr, birindeki başkasında olamaz,max takım her takım aynı üyelerle min k kez katılmalı
        
        1)n al  k al
        2)öğrencilerin herbiri kaç kez katılmış al (join)
        3)if join+k<=5 count++
        3)count/3 yaz
        */
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int count=0;
        for(int i=0;i<n;i++){
            int join=sc.nextInt();
            if(join+k<=5){
                count++;
            }
        }
        System.out.println(count/3);
        
    }
    
}
