package Runnable;

public class main {
    void main(){
        PalindromoRunnable p1 = new PalindromoRunnable("reconocer");
        PalindromoRunnable p2 = new PalindromoRunnable("Perro");

        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);


        t1.start();
        t2.start();
    }
}
