package Synchronisation;

public class Test {
    public static void main(String[] args) {
        File f;
        f = new File();
        Enfileur e = new Enfileur(f);
        Defileur d = new Defileur(f,e);

        e.setName("Enfileur");
        d.setName("Defileur");
        d.start();
        e.start();
    }
}
