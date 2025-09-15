package Modelos.SistemaOperacional;

public class SistemaOperacional {
    private String nome;
    private int tipo;

    public SistemaOperacional(String nome, int tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public int getTipo() {
        return tipo;
    }

    public static SistemaOperacional getApple() {
        return new SistemaOperacional("macOS Sequoia", 64);
    }

    public static SistemaOperacional getSamsung() {
        return new SistemaOperacional("Windows 8", 64);
    }

    public static SistemaOperacional getDell() {
        return new SistemaOperacional("Windows 10", 64);
    }
}
