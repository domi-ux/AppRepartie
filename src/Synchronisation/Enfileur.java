package Synchronisation;

public class Enfileur extends Thread{
    private File f;
    private int cpt;

    public int getCpt() {
        return cpt;
    }

    public void setCpt(int cpt) {
        this.cpt = cpt;
    }

    public Enfileur(File f){
        this.f = f;
        cpt = 0;
    }

    public void run(){
        try {
            while(this.cpt< 20){
                f.enfiler("element "+this.cpt);
                Thread.sleep(1000);
                this.cpt++;
            }
        } catch (InterruptedException e) {}
    }
}
