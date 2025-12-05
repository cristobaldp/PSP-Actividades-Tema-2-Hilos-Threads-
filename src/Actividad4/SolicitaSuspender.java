package Actividad4;

public class SolicitaSuspender {
    private boolean suspender = false;

    public synchronized void set (boolean suspender) {
        this.suspender = suspender;
        if (suspender = false) {

        notifyAll();
        }

    }

    public synchronized  void esperandoParaReanudar() {
        while (suspender) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

