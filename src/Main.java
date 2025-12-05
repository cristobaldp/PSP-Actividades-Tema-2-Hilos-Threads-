//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Creamos los hilos para imprimir cada uno la palabra pasada por parametro
Hilos h1 = new Hilos("TIC", 500);
Hilos h2 =  new Hilos("TAC", 500);

h1.start(); // Lanzamos los Hilos
h2.start();
    }

