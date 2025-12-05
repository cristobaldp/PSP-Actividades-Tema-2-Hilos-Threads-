package ActividadSincronizacion;

public class MiHilo extends Thread {
    private Contador contador;


    public MiHilo(Contador contador , String nombre) {
        super(nombre);
        this.contador = contador;


    }

    @Override
    public void run() {
        synchronized (contador) {
            for (int i = 0; i < 500; i++) {
                contador.incrementar();
            }
            System.out.println(getName() + " contador vale" + contador.getValor());
        }
    }
}
