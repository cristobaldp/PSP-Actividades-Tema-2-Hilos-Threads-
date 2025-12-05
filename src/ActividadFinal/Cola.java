package ActividadFinal;

public class Cola {
    private int elemento;
    private boolean hayElemento = false;



    public synchronized int get(int consumidorId) {
        while (!hayElemento) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        int valor = elemento;
        System.out.println("Consumidor " + consumidorId + " consume " + valor);
        hayElemento = false;
        notifyAll();
        return elemento;

    }

    public synchronized void put (int v) {
        while (hayElemento) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        elemento = v;
        System.out.println("Productor produce" + elemento);
        hayElemento = true;
        notifyAll();
    }


}
