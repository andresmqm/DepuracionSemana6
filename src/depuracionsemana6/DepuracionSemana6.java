/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package depuracionsemana6;

import java.util.Scanner;

/**
 *
 * @author amqm2
 */
public class DepuracionSemana6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // inicializar
        
        Scanner tc = new Scanner(System.in);

        int totalAsientos = 10;
        int disponibles = totalAsientos;
        int reservados = 0;
        int vendidos = 0;
        int precio = 10000;
        String[] asientos = new String[totalAsientos];

        
        for (int i = 0; i < totalAsientos; i++) {
            asientos[i] = "libre";
        }

        int opcion = 0;
        
        
        while (opcion != 5) {
            System.out.println("Teatro Moro");
            System.out.println("1) Reservar asiento");
            System.out.println("2) Cambiar reserva");
            System.out.println("3) Comprar entrada");
            System.out.println("4) Imprimir boleta");
            System.out.println("5) Salir");
            System.out.print("Opcion de preferencia: ");
            opcion = tc.nextInt();
            
            //proceso

            if (opcion == 1) {
                System.out.print("Asientos (1-10): ");
                int n = tc.nextInt() - 1;
                System.out.println("Estado actual del asiento " + (n+1) + ": " + asientos[n]);
                
                if (asientos[n].equals("libre")) {
                    asientos[n] = "reservado";
                    disponibles--;
                    reservados++;
                    System.out.println("Asiento reservado");
                } else {
                    System.out.println("Asiento Ocupado");
                }
                System.out.println("Disponibles:" + disponibles + " Reservados:" + reservados + " Vendidos:" + vendidos);

            } else if (opcion == 2) {
                System.out.print("Cambiar asientos reservado: ");
                int anterior = tc.nextInt() - 1;
                System.out.println("Asiento anterior (" + (anterior+1) + "): " + asientos[anterior]);
                if (asientos[anterior].equals("reservado")) {
                    asientos[anterior] = "libre";
                    reservados--;
                    disponibles++;
                    System.out.print("Asiento nuevo: ");
                    int nuevo = tc.nextInt() - 1;
                    System.out.println("Asiento nuevo (" + (nuevo+1) + "): " + asientos[nuevo]);
                    if (asientos[nuevo].equals("libre")) {
                        asientos[nuevo] = "reservado";
                        reservados++;
                        disponibles--;
                        System.out.println("Cambio exitoso");
                    } else {
                        System.out.println("Asiento nuevo no disponible.");
                    }
                } else {
                    System.out.println("Asiento disponible");
                }
                System.out.println("Disponibles=" + disponibles + " Reservados=" + reservados + " Vendidos=" + vendidos);

            } else if (opcion == 3) {
                System.out.print("Numero de tu asiento: ");
                int n = tc.nextInt() - 1;
                System.out.println("Comprar asiento " + (n+1) + " - Estado: " + asientos[n]);
                if (asientos[n].equals("disponible") || asientos[n].equals("reservado")) {
                    if (asientos[n].equals("reservado")) {
                        reservados--;
                    } else {
                        disponibles--;
                    }
                    asientos[n] = "vendido";
                    vendidos++;
                    System.out.println("Compra exitosa");
                } else {
                    System.out.println("Lo siento, asiento no seleccionaado");
                }
                System.out.println("Disponibles=" + disponibles + " Reservados=" + reservados + " Vendidos=" + vendidos);
                
                //salida

            } else if (opcion == 4) {
                System.out.println("BOLETA");
                System.out.println("Entradas vendidas: " + vendidos);
                System.out.println("Precio: " + precio);
                System.out.println("Total: " + (vendidos * precio));

            } else if (opcion == 5) {
                System.out.println("Gracias por preferirnos, pronto regreso");
            } else {
                System.out.println("Opcion incorrecta");
            }
        }

        tc.close();
    }
    
}
