import java.util.*;

public class FreightCalculator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        char zone = 'E';
        double weight = 60;
        boolean hazardous = true;
        boolean priority = true;
        double rate = 0;

        if(zone == 'N')
            rate = 12;
        else if(zone == 'S')
            rate = 15;
        else if(zone == 'E')
            rate = 18;
        else if(zone == 'W')
            rate = 14;

        double base = weight * rate;
        double heavy = 0;
        double hazard = 0;

        if(weight > 50) {
            heavy = base * 0.10;
        }
        if(hazardous) {
            hazard = 500;
        }

        double total = base + heavy + hazard;
        if(priority) {
            total = total * 1.25;
        }

        System.out.println("Zone Base Charge : Rs " + base);
        System.out.println("Heavy Fee : Rs " + heavy);
        System.out.println("Hazard Escort Fee : Rs " + hazard);
        System.out.println("Priority Total : Rs " + total);
    }
}
