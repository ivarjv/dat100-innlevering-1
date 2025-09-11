import java.util.Scanner;

public class OppgaveO1 {
    public static void main(String args[]) {
    
      
        double Trinn1 = 0.017;
        double Trinn2 = 0.04;
        double Trinn3 = 0.137;
        double Trinn4 = 0.167;
        double Trinn5 = 0.177;
       
        Scanner in = new Scanner(System.in);
       
        System.out.print("Hva er din bruttolønn?: ");
        double bruttolønn = in.nextDouble();
        double trinnskatt = 0;
        

        // Trinn 1
        if (bruttolønn > 217400) {
            if (bruttolønn > 306050) {
                double grunnlag = 306050 - 217400;
                trinnskatt += grunnlag * Trinn1;
            } else {
                double grunnlag = bruttolønn - 217400;
                trinnskatt += grunnlag * Trinn1;
            }
            
        // Trinn 2
        }  if (bruttolønn > 306050) {
            if (bruttolønn > 697150) {
                double grunnlag = 697150 - 306050;
                trinnskatt += grunnlag * Trinn2;
            } else {
                double grunnlag = bruttolønn - 306050;
                trinnskatt += grunnlag * Trinn2;
            }
               
        // Trinn 3        
        }  if (bruttolønn > 697150) {
            if (bruttolønn > 942400) {
                double grunnlag = 942400 - 697150;
                trinnskatt += grunnlag * Trinn3;
            } else {
                double grunnlag = bruttolønn - 697150;
                trinnskatt += grunnlag * Trinn3;
            }
                 
        // Trinn 4
        }  if (bruttolønn > 942400) {
            if (bruttolønn > 1419750) {
                double grunnlag = 1419750 - 942400;
                trinnskatt += grunnlag * Trinn4;
            } else {
                double grunnlag = bruttolønn - 942400;
                trinnskatt += grunnlag * Trinn4;
            }
                 
        // Trinn 5
        }  if (bruttolønn > 1419750) {
            double grunnlag = bruttolønn - 1419750;
            trinnskatt += grunnlag * Trinn5;  
                 
        }
        int trinnskattInt = (int) trinnskatt;
        System.out.println("Trinnskatten blir da: " + trinnskattInt);
    }
}
