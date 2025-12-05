package PalindromoThreads;

public class PalindromoThreads extends Thread {
    String palabra; // Variable que guarda la palabra a comprobar

    public PalindromoThreads(String palabra) { // Creamos el constructor
        this.palabra = palabra;

    }

    public boolean esPalindromo() { // Metodo booleano para comprobar que la palabra es palindromo
        int letrasTotales = palabra.length();
        for (int i = 0; i < letrasTotales / 2; i++) { // Recorremos la mitad de la palabra comparando letras simetricas
            // Si una pareja de letras no coincide ya no es palindromo
            if (palabra.charAt(i) != palabra.charAt(letrasTotales - 1) - i) {
                return false;
            }


        }
        return true;
    }

    @Override  // Metodo que ejecuta el hilo cuando llamas al start
    public void run() {
        if (esPalindromo()) {
            System.out.println("La palabra: " + palabra + "  es palindromo");
        } else {
            System.out.println("La palabra: " + palabra + " no es palindromo");
        }
    }
}
