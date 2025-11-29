import java.awt.*;
import java.time.LocalTime;

public record AlarmClock(LocalTime alarmTime) implements Runnable {

    @Override
    public void run() {
        while (LocalTime.now().isBefore(alarmTime)) {
            try {
                Thread.sleep(1000);
                LocalTime now = LocalTime.now();
                System.out.printf("\r%02d:%02d:%02d", now.getHour(), now.getMinute(), now.getSecond());
            } catch (InterruptedException e) {
                System.out.println("AlarmClock thread interrupted");
            }
        }
        System.out.println("\nAlarm noises");
        Toolkit.getDefaultToolkit().beep();
    }
}
