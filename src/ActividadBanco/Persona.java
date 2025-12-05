package ActividadBanco;

public class Persona extends Thread{

    private Cuenta cuenta;
    public Persona(Cuenta cuenta, String nombre){
        super(nombre);
        this.cuenta = cuenta;
    }


    @ Override
    public void run(){
        for (int i = 0; i < 3; i++) {
            cuenta.retirarSaldo(10,getName());


        }
    }
}
