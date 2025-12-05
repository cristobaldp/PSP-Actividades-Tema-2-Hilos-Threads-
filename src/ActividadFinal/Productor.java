package ActividadFinal;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Productor extends Thread {

    Cola cola;

    public Productor(Cola cola) {
        this.cola = cola;
    }


    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            cola.put(i);
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            Logger.getLogger(Productor.class.getName()).log(Level.SEVERE, null, ex);
        }
    }


}
