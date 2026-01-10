package Synchronisation;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.concurrent.Semaphore;

public class MonThread extends Thread{
    private String s;
    private Semaphore sem;

    public MonThread(String s, Semaphore sem){this.s = s; this.sem = sem;}

    public void run(){
        try {
            sem.acquire();
            System.out.println(s+" a un permis ("+sem.availablePermits()+" restants)"+" : " +
                    LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()),ZoneId.systemDefault()));
            Thread.sleep(10);
            sem.release();
            System.err.println(s+" n'a plus de permis ("+sem.availablePermits()+" restants)"+" : "+
                    LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()),ZoneId.systemDefault()));
        } catch (InterruptedException e) {System.out.println(e.getMessage());}
    }

    public static void main(String[] args) {
        Semaphore sem = new Semaphore(3);
        for (int i = 0; i < 5; i++) {
            MonThread mt = new MonThread("toto "+i, sem);
            mt.start();
        }
    }
}
