package Runnable;

public class PalindromoRunnable implements Runnable {
    String palabra;

    public PalindromoRunnable(String palabra) {
        this.palabra = palabra;

    }

    public boolean esPalindromo() { // Metodo booleano para comprobar que la palabra es palindromo
        int letrasTotales = palabra.length();

        for (int i = 0; i < letrasTotales / 2; i++) {// Recorremos la mitad de la palabra comparando letras simetricas
            // Si una pareja de letras no coincide ya no es palindromo
            if (palabra.charAt(i) != palabra.charAt(letrasTotales - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void run() {
        if (esPalindromo()) {
            System.out.println("La palabra: " + palabra + "  es palindromo");
        } else {
            System.out.println("La palabra: " + palabra + "  no es palindromo");
        }
    }


}
