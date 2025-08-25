import java.util.Random;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception 
    {

        String[] frukt = {"Mörrot", "Potäter", "Peaches", "Käpple", "Kött"};
        Random frukt_val = new Random();
        int val = frukt_val.nextInt(5);
        System.out.println("Du har 3 försök att gissa rätt frukt du kan välja mellan");
        for (int i= 0; i<frukt.length; i++)
        {
            int x = i;
            x++;
            if (i > 4 )
            {
                System.out.println("frukt nr "+ x +" " + frukt[i] + ", ");
            }
            else 
            {System.out.println("Frukt nr " + x + " " +frukt[i]);}
        }
        Scanner tb = new Scanner(System.in);
        int x = 0;
        for (int i = 0; i<3; i++)
        {
            x = i+1;
            System.out.println("Gissning nr "+ x);
            System.out.println("skriv frukt nr");
            int gissning = tb.nextInt(); 
                if (gissning == val + 1)
                {
                    break;
                }
                else
                {
                    System.out.println("fel svar");
                }
                
        }
        x++;
        tb.close();
        if (x<=3)
        {
            System.out.println("Snyggt du klarade det på försök " + + x + "!!");
        }
        else
        {
            System.out.println("Ajdå du klarade det tyvär inte");
            System.out.println("rätt svar va " + frukt[val] + " Lycka till nästa gång!");
        }
    }   
}
