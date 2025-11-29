import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;

        while(alarmTime == null) {
            try{
                System.out.print("Enter time (HH:MM:SS): ");
                String inputTime = sc.nextLine();

                alarmTime = LocalTime.parse(inputTime, dtf);
                System.out.println("Alarm set for "+inputTime);
            }
            catch(Exception e){
                System.out.println("Invalid time enter");
            }
        }

        AlarmClock alarmClock = new AlarmClock(alarmTime);
        Thread alarmClockThread = new Thread(alarmClock);
        alarmClockThread.start();
        sc.close();
    }
}
