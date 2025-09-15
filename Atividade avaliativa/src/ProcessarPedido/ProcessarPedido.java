package ProcessarPedido;

import Modelos.Computadores.Computador;

public class ProcessarPedido {
    public static void enviar(Computador[] computadores) {
        System.out.println("\n=== ENVIO DO PEDIDO ===");
        System.out.println("Pedido enviado...");
        int contador = 1;
        for (int i = 0; i < computadores.length; i++) {
            Computador c = computadores[i];
            if (c != null) {
                System.out.println("\n=== PC " + contador + " ===");
                c.mostraPCConfigs();
                System.out.println("---------------------------");
                contador++;
            }
        }
    }
}

