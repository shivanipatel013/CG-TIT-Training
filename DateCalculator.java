import java.util.*;

public class DateCalculator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int day = 28;
        int month = 2;
        int year = 2024;

        int a[] = {31,28,31,30,31,30,31,31,30,31,30,31};

        if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            a[1] = 29;
        }
        day++;

        if(day > a[month-1]) {
            day = 1;
            month++;
        }
        if(month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%d", day, month, year);
    }
}