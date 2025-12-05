package ActividadBanco;

public class Cuenta {
    private int saldo;

    public Cuenta(int saldo) {
        this.saldo = saldo;

    }

    public synchronized int getSaldo() {
        return saldo;
    }

    public synchronized void retirarSaldo(int cantidad, String nombre) {
        if (saldo >= cantidad) {
            System.out.println(nombre + " retira  " + cantidad);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {

            }
            restar(cantidad);
            System.out.println("Quedan  " + saldo + "  euros");
        }else{
            System.out.println("Saldo insuficiente");
        }
    }

    public synchronized void restar(int cantidad) {
        saldo = saldo - cantidad;
    }

}
