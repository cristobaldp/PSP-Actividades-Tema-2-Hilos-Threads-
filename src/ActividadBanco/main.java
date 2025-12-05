package ActividadBanco;

public class main {
    public static void main(String[] args) {
        Cuenta c = new Cuenta(40);
        Persona p1 = new Persona(c, "Maria");
        Persona p2 = new Persona(c, "Pedro");

        p1.start();
        p2.start();



    }
}
