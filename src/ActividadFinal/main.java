package ActividadFinal;

public class main {
    public static void main(String[] args) {
        Cola cola = new Cola();
        Productor productor = new Productor(cola);
        Consumidor consumidor = new Consumidor(cola,1 );
       Consumidor consumidor2 = new Consumidor(cola, 2);

        productor.start();
        consumidor.start();
        consumidor2.start();

    }
}
