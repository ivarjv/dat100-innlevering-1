import java.util.Scanner;

public class OppgaveO2a {
    public static void main(String args[]) {
        
        Scanner in = new Scanner(System.in);
            System.out.print("Poengsum: ");
                int poeng = in.nextInt();
        
        if (poeng < 0 || poeng > 100) {
            System.out.print("Ugyldig poengsum");
        }
        else { 
            switch (poeng) {
                case 100,99,98,97,96,95,94,93,92,91,90:
                    System.out.print("A");
                    break;        
                case 89,88,87,86,85,84,83,82,81,80:
                    System.out.print("B");
                    break;
                case 79,78,77,76,75,74,73,72,71,70,69,68,67,66,65,64,63,62,61,60:
                    System.out.print("C");
                    break;
                case 59,58,57,56,55,54,53,52,51,50:
                    System.out.print("D");
                    break;
                 case 49,48,47,46,45,44,43,42,41,40:
                    System.out.print("E");
                    break;    
                default:  
                    System.out.print("F");
            }
        }   
    }
}