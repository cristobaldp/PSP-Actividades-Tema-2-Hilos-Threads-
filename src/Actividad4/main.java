package Actividad4;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {


        SolicitaSuspender solicitarSuspension = new SolicitaSuspender();
        MiHiloSuspender hilo = new MiHiloSuspender(solicitarSuspension);
        hilo.start();


        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un valor");


        String entrada = sc.nextLine();

        if (entrada.equalsIgnoreCase("S")) {
            solicitarSuspension.set(true);
        }
        else if(entrada.equalsIgnoreCase("*")){
            hilo.detenerHilo();
        }
        else if (entrada.equalsIgnoreCase("R")){


        }
    }


    }

