package Calculadora;

public class OpeMath extends Thread {

    int numero1;
    int numero2;
    int eleccion;

    public OpeMath(int numero1, int numero2, int eleccion) { // Creamos el constructor
        this.numero1 = numero1;
        this.numero2 = numero2;
        this.eleccion = eleccion;

    }

    @Override
    public void run() {

        switch (eleccion) {
            case 1:
                System.out.println("-----Has elegido la suma----");
                System.out.println("Resultado: " + (numero1 + numero2));
                break;
            case 2:
                System.out.println("-----Has elegido la resta----");
                System.out.println("Resultado: " + (numero1 - numero2));
                break;
            case 3:
                System.out.println("-----Has elegido la multiplicacion----");
                System.out.println("Resultado: " + (numero1 * numero2));
                break;
            case 4:
                System.out.println("-----Has elegido la division----");
                if (numero2 != 0) {
                    System.out.println("Resultado: " + (numero1 / numero2));

                } else {
                    System.out.println("Resultado: No se puede dividir por 0");
                }
                break;


        }
    }
}
