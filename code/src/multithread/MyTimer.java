package multithread;

import java.sql.Date;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Timer;
import java.util.TimerTask;

public class MyTimer {
    public static void main(String[] args) {
        Timer t = new Timer();
        t.schedule(new Me(), Date.from(LocalDateTime.of(2023, 10, 18, 16, 1, 0).atZone(ZoneId.systemDefault()).toInstant()),
                10_000L);
    }
}

class Me extends TimerTask {
    @Override
    public void run() {
        System.out.println("launched");
    }
}