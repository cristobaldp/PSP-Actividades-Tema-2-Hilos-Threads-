package Actividad4;

public class MiHiloSuspender extends Thread {
    int contador = 0;
    boolean terminar = false;
    SolicitaSuspender monitor = new SolicitaSuspender();


    public MiHiloSuspender(SolicitaSuspender monitor) {
        this.monitor = monitor;
    }


    public void detenerHilo() {
        terminar = true;
        System.out.println("Hilo terminado");
    }

    public void iniciarHilo() {

    }

    @Override
    public void run() {
        while (!terminar) {
            try {

                monitor.esperandoParaReanudar(); // Llamamos al metodo solicitar reaundar
                contador++;
                System.out.println("Contador" + contador);
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Error al iniciar el Hilo");
            }


        }
        System.out.println("Hilo terminado");
    }


}
