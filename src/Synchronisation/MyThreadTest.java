package Synchronisation;

public class MyThreadTest {
    private static int count;
    public static synchronized void increment(){
        count++;
    }
    public static void main(String[] args) {
        Thread thread = new Thread(new Runnable() {
            public void run() {
                for (int i = 0; i < 2000; i++) {
                    increment();
                    System.out.println(Thread.currentThread().getName()+": "+count);
                }
            }
        });

        Thread thread2 = new Thread(new Runnable() {
            public void run() {
                for (int i = 0; i < 2000; i++) {
                    increment();
                    System.out.println(Thread.currentThread().getName()+": "+count);
                }
            }
        });

        thread.setName("Toto");
        thread2.setName("Tata");
        thread.start();
        thread2.start();

        try {
            thread.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Count = "+count);

    }
}
