public class WaterBill {
    static void calculateBill(int usage) {
        double charge, rebate, levy, total;
        charge = (usage <= 20)
                ? usage * 15
                : (usage <= 50)
                ? (20 * 15) + (usage - 20) * 28
                : (20 * 15) + (30 * 28) + (usage - 50) * 42;

        rebate = (usage < 15) ? 100 : 0;
        levy = (usage > 60) ? charge * 12 / 100 : 0;
        total = charge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f | ", charge);
        System.out.printf("Rebate: Rs %.2f | ", rebate);
        System.out.printf("Levy (12%%): Rs %.2f | ", levy);
        System.out.printf("Total: Rs %.2f", total);
    }

    public static void main(String[] args) {
        int usage = 65;
        calculateBill(usage);
    }
}