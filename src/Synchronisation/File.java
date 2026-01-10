package Synchronisation;

import java.util.ArrayList;

public class File extends ArrayList<Object> {
    private static final long serialVersionUID = 1L;
    public synchronized void enfiler(Object o) throws InterruptedException {
        System.out.println("Enfilage de "+o.toString());
        this.add(o);
        if(this.size() >= 1) this.notify();
    }

    public synchronized Object defiler(){
        if(this.size()==0){
            try{
                this.wait();
            } catch (InterruptedException e) {}
        }
        Object o = this.get(0);
        System.out.println("Défilage de "+o.toString());
        this.remove(0);
        return 0;
    }
}
