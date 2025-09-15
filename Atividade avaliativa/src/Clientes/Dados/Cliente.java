package Clientes.Dados;

import Modelos.Computadores.Computador;

public class Cliente {
    private String nome;
    private String cpf;
    private int matricula;
    private Computador[] computadores;
    private int qtdComputadores;

    public Cliente(String nome, String cpf, int matricula) {
        this.nome = nome;
        this.cpf = cpf;
        this.matricula = matricula;
        this.computadores = new Computador[10];
        this.qtdComputadores = 0;
    }

    public void comprar(Computador c) {
        if (qtdComputadores < computadores.length) {
            computadores[qtdComputadores] = c;
            qtdComputadores++;
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public int getMatricula() {
        return matricula;
    }

    public Computador[] getComputadores() {
        return computadores;
    }

    public int getQtdComputadores() {
        return qtdComputadores;
    }

    public float calculaTotalCompra() {
        float total = 0f;
        for (int i = 0; i < qtdComputadores; i++) {
            if (computadores[i] != null) {
                total = total + computadores[i].getPreco();
            }
        }
        return total;
    }

    public String detalharCalculo() {
        String resultado = "";
        for (int i = 0; i < qtdComputadores; i++) {
            if (computadores[i] != null) {
                if (!resultado.equals("")) {
                    resultado = resultado + " + ";
                }
                float preco = computadores[i].getPreco();
                int centavos = Math.round(preco * 100f);
                int reais = centavos / 100;
                int resto = Math.abs(centavos % 100);
                String sCent = (resto < 10) ? ("0" + resto) : ("" + resto);
                resultado = resultado + "R$" + reais + "." + sCent;
            }
        }
        return resultado;
    }
}
