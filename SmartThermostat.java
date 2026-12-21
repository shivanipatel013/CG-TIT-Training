public class SmartThermostat {
    static void checkMode(char season, int temp) {
        String mode = "";

        switch (season) {
            case 'S':
                if (temp > 28) {
                    mode = "High Cool";
                }
                else if (temp >= 23) {
                    mode = "Eco Cool";
                }
                else {
                    mode = "Fan Only";
                }
                System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: " + mode);
                break;

            case 'W':
                if (temp < 16) {
                    mode = "High Heat";
                }
                else if (temp <= 22) {
                    mode = "Eco Heat";
                }
                else {
                    mode = "Fan Only";
                }
                System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: " + mode);
                break;
            default:
                System.out.println("Invalid Season");
        }
    }
    public static void main(String[] args) {
        char season = 'S';
        int temp = 26;
        checkMode(season, temp);
    }
}