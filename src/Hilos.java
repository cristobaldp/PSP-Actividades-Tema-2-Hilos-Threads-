public class Hilos extends Thread{
    String palabra;
    int tiempo;

    public Hilos (String palabra, int tiempo){
        this.palabra = palabra;
        this.tiempo = tiempo;

    }
    @Override
    public void run(){
        while (true){  // Ejecutamos el hilo hasta que se detenga manualmente
            System.out.println(palabra); // Mostramos la palabra correspondiente
            try {
                Thread.sleep(tiempo); // Intentamos pausar el hilo durante el tiempo indicado
                // Con sleep detenemos temporalmente el hilo sin que este afecte a los demas
            } catch (InterruptedException e) {
                System.out.println("El hilo" + palabra + "fue interrumpido");
                throw new RuntimeException(e);
            }
        }
    }

}
