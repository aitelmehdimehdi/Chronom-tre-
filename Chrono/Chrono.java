package Chrono;

public class Chrono extends Thread {
    private int hours;
    private int minutes;
    private int seconds;

    private boolean running = false;
    private boolean paused = false;

    public Chrono(String str) {
        hours = 0;
        minutes = 0;
        seconds = 0;
    }

    public Chrono() {
        this("");
    }

    public void show() {
        System.out.println(hours + " : " + minutes + " : " + seconds);
    }

    public void run() {
        while (true) {
            try {
                Thread.sleep(1000); // Attendre 1 seconde
                synchronized (this) {
                    if (running && !paused) {
                        increment();
                        show();
                    }
                }
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public synchronized void increment() {
        seconds++;
        if (seconds >= 60) {
            seconds = 0;
            minutes++;
            if (minutes >= 60) {
                minutes = 0;
                hours++;
            }
        }
    }

    public synchronized void startChrono() {
        running = true;
        paused = false;
    }

    public synchronized void pauseChrono() {
        paused = true;
    }

    public synchronized void stopChrono() {
        running = false;
        paused = false;
        hours = 0;
        minutes = 0;
        seconds = 0;
    }

    public synchronized int getHours() {
        return hours;
    }

    public synchronized int getMinutes() {
        return minutes;
    }

    public synchronized int getSeconds() {
        return seconds;
    }

    public synchronized String getTimeAsString() {
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    public synchronized boolean isPaused() {
        return paused;
    }
}