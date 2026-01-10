package Synchronisation;

public class Defileur extends Thread{
    private File f;
    private Enfileur e;
    public Defileur(File f, Enfileur e){
        this.f = f;
        this.e = e;
    }
    public void run() {
        try {
            while (true) {

                Thread.sleep(2000);


                f.defiler();
                e.setCpt(e.getCpt() - 1);
            }
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
    }
}
