package Modelos.Computadores;

import Modelos.HardwareBasico.HardwareBasico;
import Modelos.MemoriaUSB.MemoriaUSB;
import Modelos.SistemaOperacional.SistemaOperacional;

public class Computador {
    private String marca;
    private float preco;
    private HardwareBasico[] hardwares;
    private SistemaOperacional sistema;
    private MemoriaUSB memoriaUSB;

    public Computador(String marca, float preco,
                      HardwareBasico[] hardwares,
                      SistemaOperacional sistema) {
        this.marca = marca;
        this.preco = preco;
        this.hardwares = hardwares;
        this.sistema = sistema;
        this.memoriaUSB = null;
    }

    public void addMemoriaUSB(MemoriaUSB usb) {
        this.memoriaUSB = usb;
    }


    public float getPreco() {
        return preco;
    }
    private String formatMoeda(float valor) {
        int centavos = Math.round(valor * 100f);
        int reais = centavos / 100;
        int resto = Math.abs(centavos % 100);
        String sCent = (resto < 10) ? ("0" + resto) : ("" + resto);
        return reais + "." + sCent;
    }


    public void mostraPCConfigs() {
        System.out.println("Marca: " + marca);
        System.out.println("Preço: R$" + formatMoeda(preco));
        for (int i = 0; i < hardwares.length; i++) {
            HardwareBasico h = hardwares[i];
               System.out.println(h.getNome() + ": " + h.getCapacidade() + " " + h.getUnidade());
        }
        System.out.println("Sistema: " + sistema.getNome() + " (" + sistema.getTipo() + " bits)");
        if (memoriaUSB != null) {
            System.out.println("Memória USB: " + memoriaUSB.getNome() + " " +
                    memoriaUSB.getCapacidade() + " " + memoriaUSB.getUnidade());
        }
    }
}
