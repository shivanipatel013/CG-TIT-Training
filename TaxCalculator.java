import java.util.*;

public class TaxCalculator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        double income = 1400000;
        double tax = 0, cess, total, net;

        if(income > 1200000) {
            tax = 20000 + 50000 + (income - 1200000) * 0.15;
        }
        else if(income > 700000) {
            tax = 20000 + (income - 700000) * 0.10;
        }
        else if(income > 300000) {
            tax = (income - 300000) * 0.05;
        }

        cess = tax * 0.04;
        total = tax + cess;
        net = income - total;

        System.out.println("Base Tax : Rs " + tax);
        System.out.println("Cess : Rs " + cess);
        System.out.println("Total Tax : Rs " + total);
        System.out.println("Net Take-Home : Rs " + net);
    }
}