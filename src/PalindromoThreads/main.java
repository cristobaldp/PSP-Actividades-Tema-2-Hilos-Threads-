package PalindromoThreads;

public class main {
    void main() {
        PalindromoThreads p1 = new PalindromoThreads("ana");

        PalindromoThreads p2  = new PalindromoThreads("Pedro");

        p1.start();
        p2.start();

    }
}
