import java.util.*;

public class Clock {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int hour = 3;
        int minute = 30;

        double hourAngle, minuteAngle, angle;
        hourAngle = (hour % 12) * 30 + minute * 0.5;
        minuteAngle = minute * 6;
        angle = Math.abs(hourAngle - minuteAngle);

        if(angle > 180) {
            angle = 360 - angle;
        }
        System.out.println("Smaller Hand Angle at " + hour + ":" + minute+ " -> " + angle + " degrees");
    }
}