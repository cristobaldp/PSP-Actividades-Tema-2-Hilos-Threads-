package ActividadSincronizacion;

public class main {
    public static void main(String[] args) {
        Contador contador = new Contador(100);

        MiHilo h1 = new MiHilo(contador, "Hilo1");
        MiHilo h2 = new MiHilo(contador, "Hilo2");
        MiHilo h3 = new MiHilo(contador, "Hilo3");
        MiHilo h4 = new MiHilo(contador, "Hilo4");
        MiHilo h5 = new MiHilo(contador, "Hilo5");


        h1.start();
        h2.start();
        h3.start();
        h4.start();
        h5.start();


        try {
            h1.join();
            h2.join();
            h3.join();

            h4.join();
            h5.join();
        } catch (Exception e) {
            System.out.println(e);
            System.out.println("Fin de el programa");
        }


    }
}
