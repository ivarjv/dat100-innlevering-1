import java.util.Scanner;

public class OppgaveO3 {
    public static void main(String args[]) {
        
        Scanner in = new Scanner(System.in);
       
        System.out.print("Skriv et heltall mellom 1 og 20: "); 
    
        int n = in.nextInt();
        
        if (n < 1 || n > 20)
            System.out.println("Du fulgte ikke instrukster, start på nytt");
        else {   
            long nf = 1;
            for (int a = 1; a <= n; a++) {
                
                nf = nf * a;
            
            }
            System.out.println(n + "! = " + nf);
        }
    }
}