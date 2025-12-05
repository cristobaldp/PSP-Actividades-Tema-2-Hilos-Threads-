package ActividadFinal;

public class Consumidor extends Thread {
    Cola cola;
    int id;

    public Consumidor(Cola cola, int id) {
        this.id = id;
        this.cola = cola;



    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            cola.get(id);
            try{
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
