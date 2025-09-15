package app.PCMania;

import java.util.Scanner;
import Clientes.Dados.Cliente;
import Modelos.Computadores.Computador;
import Modelos.HardwareBasico.HardwareBasico;
import Modelos.MemoriaUSB.MemoriaUSB;
import Modelos.SistemaOperacional.SistemaOperacional;
import ProcessarPedido.ProcessarPedido;

public class PCMania {
    private static String[] cpfsRegistrados = new String[100];
    private static int qtdCpfs = 0;
    private static int[] matriculasRegistradas = new int[100];
    private static int qtdMatriculas = 0;

    private static boolean cpfJaUsado(String cpf) {
        for (int i = 0; i < qtdCpfs; i++) {
            if (cpfsRegistrados[i].equals(cpf)) {
                return true;
            }
        }
        return false;
    }

    private static void registrarCpf(String cpf) {
        if (qtdCpfs < cpfsRegistrados.length) {
            cpfsRegistrados[qtdCpfs] = cpf;
            qtdCpfs++;
        }
    }

    private static boolean matriculaJaUsada(int matricula) {
        for (int i = 0; i < qtdMatriculas; i++) {
            if (matriculasRegistradas[i] == matricula) {
                return true;
            }
        }
        return false;
    }

    private static void registrarMatricula(int matricula) {
        if (qtdMatriculas < matriculasRegistradas.length) {
            matriculasRegistradas[qtdMatriculas] = matricula;
            qtdMatriculas++;
        }
    }

    private static String formatMoeda(float valor) {
        int centavos = Math.round(valor * 100f);
        int reais = centavos / 100;
        int resto = Math.abs(centavos % 100);
        String sCent = (resto < 10) ? ("0" + resto) : ("" + resto);
        return reais + "." + sCent;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do cliente: ");
        String nome = sc.nextLine();

        System.out.print("CPF do cliente: ");
        String cpf = sc.nextLine();

        if (cpfJaUsado(cpf)) {
            System.out.println("❌ Já existe um pedido para este CPF.");
            sc.close();
            return;
        }

        System.out.print("Digite sua matrícula: ");
        int matricula = sc.nextInt();
        sc.nextLine();

        if (matriculaJaUsada(matricula)) {
            System.out.println("❌ Matrícula já utilizada por outro cliente.");
            sc.close();
            return;
        }

        Cliente cliente = new Cliente(nome, cpf, matricula);
        registrarMatricula(matricula);

        float precoPromo1 = cliente.getMatricula();
        float precoPromo2 = cliente.getMatricula() + 1234f;
        float precoPromo3 = cliente.getMatricula() + 5678f;

        Computador promo1 = new Computador("Apple", precoPromo1,
                HardwareBasico.getApple(),
                SistemaOperacional.getApple());
                promo1.addMemoriaUSB(MemoriaUSB.getApple());

        Computador promo2 = new Computador("Samsung", precoPromo2,
                HardwareBasico.getSamsung(),
                SistemaOperacional.getSamsung());
        promo2.addMemoriaUSB(MemoriaUSB.getSamsung());

        Computador promo3 = new Computador("Dell", precoPromo3,
                HardwareBasico.getDell(),
                SistemaOperacional.getDell());
        promo3.addMemoriaUSB(MemoriaUSB.getDell());

        boolean comprouAoMenosUm = false;
        boolean escolheu1 = false;
        boolean escolheu2 = false;
        boolean escolheu3 = false;
        int opcao = -1;

        do {
            System.out.println("\n=== MENU DE PROMOÇÕES ===");

            if (!escolheu1) {
                System.out.println("\n--- Promoção 1 - Apple ---");
                promo1.mostraPCConfigs();
                System.out.println("Preço mostrado: R$" + formatMoeda(precoPromo1));
                System.out.println("---------------------------");
            }

            if (!escolheu2) {
                System.out.println("\n--- Promoção 2 - Samsung ---");
                promo2.mostraPCConfigs();
                System.out.println("Preço mostrado: R$" + formatMoeda(precoPromo2));
                System.out.println("---------------------------");
            }

            if (!escolheu3) {
                System.out.println("\n--- Promoção 3 - Dell ---");
                promo3.mostraPCConfigs();
                System.out.println("Preço mostrado: R$" + formatMoeda(precoPromo3));
                System.out.println("---------------------------");
            }

            System.out.println("0 - Finalizar compra");
            System.out.print("Código: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    if (!escolheu1) {
                        Computador escolhido = new Computador("Apple", precoPromo1,
                                HardwareBasico.getApple(),
                                SistemaOperacional.getApple());
                        escolhido.addMemoriaUSB(MemoriaUSB.getApple());
                        cliente.comprar(escolhido);
                        escolheu1 = true;
                        comprouAoMenosUm = true;
                    } else {
                        System.out.println("⚠️ Promoção 1 já escolhida.");
                    }
                    break;

                case 2:
                    if (!escolheu2) {
                        Computador escolhido = new Computador("Samsung", precoPromo2,
                                HardwareBasico.getSamsung(),
                                SistemaOperacional.getSamsung());
                        escolhido.addMemoriaUSB(MemoriaUSB.getSamsung());
                        cliente.comprar(escolhido);
                        escolheu2 = true;
                        comprouAoMenosUm = true;
                    } else {
                        System.out.println("⚠️ Promoção 2 já escolhida.");
                    }
                    break;

                case 3:
                    if (!escolheu3) {
                        Computador escolhido = new Computador("Dell", precoPromo3,
                                HardwareBasico.getDell(),
                                SistemaOperacional.getDell());
                        escolhido.addMemoriaUSB(MemoriaUSB.getDell());
                        cliente.comprar(escolhido);
                        escolheu3 = true;
                        comprouAoMenosUm = true;
                    } else {
                        System.out.println("⚠️ Promoção 3 já escolhida.");
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        System.out.println("\n=== RESUMO DO PEDIDO ===");
        System.out.println("Cliente: " + cliente.getNome() + " - CPF: " + cliente.getCpf());

        if (!comprouAoMenosUm || cliente.getQtdComputadores() < 2) {
            System.out.println("❌ Pedido não concluído (é necessário escolher pelo menos 2 PCs).");
            registrarCpf(cpf);
            sc.close();
            return;
        }

        for (int i = 0; i < cliente.getQtdComputadores(); i++) {
            System.out.println("\n=== PC " + (i + 1) + " ===");
            cliente.getComputadores()[i].mostraPCConfigs();
        }

        System.out.println("\nCálculo: " + cliente.detalharCalculo());
        System.out.println("Total: R$" + formatMoeda(cliente.calculaTotalCompra()));

        ProcessarPedido.enviar(cliente.getComputadores());
        registrarCpf(cpf);
        sc.close();
    }
}
