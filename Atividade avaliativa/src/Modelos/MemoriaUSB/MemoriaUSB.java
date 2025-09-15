package Modelos.MemoriaUSB;

public class MemoriaUSB {
    private String nome;
    private int capacidade;
    private String unidade;

    public MemoriaUSB(String nome, int capacidade, String unidade) {
        this.nome = nome;
        this.capacidade = capacidade;
        this.unidade = unidade;
    }

    public String getNome() {
        return nome;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public String getUnidade() {
        return unidade;
    }

    public static MemoriaUSB getApple() {
        return new MemoriaUSB("Pen-drive", 16, "GB");
    }

    public static MemoriaUSB getSamsung() {
        return new MemoriaUSB("Pen-drive", 32, "GB");
    }

    public static MemoriaUSB getDell() {
        return new MemoriaUSB("HD Externo", 1, "TB");
    }
}
