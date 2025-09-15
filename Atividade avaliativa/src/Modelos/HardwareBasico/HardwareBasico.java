package Modelos.HardwareBasico;

public class HardwareBasico {
    private String nome;
    private float capacidade;
    private String unidade;

    public HardwareBasico(String nome, float capacidade, String unidade) {
        this.nome = nome;
        this.capacidade = capacidade;
        this.unidade = unidade;
    }

    public String getNome() {
        return nome;
    }

    public float getCapacidade() {
        return capacidade;
    }

    public String getUnidade() {
        return unidade;
    }

    public static HardwareBasico[] getApple() {
        HardwareBasico[] hardwares = new HardwareBasico[3];
        hardwares[0] = new HardwareBasico("Processador Core i3", 2200f, "MHz");
        hardwares[1] = new HardwareBasico("Memória RAM", 8f, "GB");
        hardwares[2] = new HardwareBasico("HD", 500f, "GB");
        return hardwares;
    }

    public static HardwareBasico[] getSamsung() {
        HardwareBasico[] hardwares = new HardwareBasico[3];
        hardwares[0] = new HardwareBasico("Processador Core i5", 3370f, "MHz");
        hardwares[1] = new HardwareBasico("Memória RAM", 16f, "GB");
        hardwares[2] = new HardwareBasico("HD", 1f, "TB");
        return hardwares;
    }

    public static HardwareBasico[] getDell() {
        HardwareBasico[] hardwares = new HardwareBasico[3];
        hardwares[0] = new HardwareBasico("Processador Core i7", 4500f, "MHz");
        hardwares[1] = new HardwareBasico("Memória RAM", 32f, "GB");
        hardwares[2] = new HardwareBasico("HD", 2f, "TB");
        return hardwares;
    }
}
