package Aplicaçao;


import Pc.Computador;
import Pc.HardwareBasico;
import Pc.MemoriaUSB;
import Pc.SistemaOperacional;
import Pedido.ProcessarPedido;
import cliente.Cliente;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double precoBase = 2164;

        // Dados estáticos das promoções
        Computador pc1 = new Computador("Apple", (float)precoBase);
        pc1.adicionaHardware(0, new HardwareBasico("Pentium Core i3", 2200, "MHz"));
        pc1.adicionaHardware(1, new HardwareBasico("Memória RAM", 8, "GB"));
        pc1.adicionaHardware(2, new HardwareBasico("HD", 500, "GB"));
        pc1.adicionaSistemaOperacional(new SistemaOperacional("macOS Sequoia", 64));
        pc1.adicionaMemoriaUSB(new MemoriaUSB("Pen-drive", 16));

        Computador pc2 = new Computador("Samsung", (float)(precoBase + 1234));
        pc2.adicionaHardware(0, new HardwareBasico("Pentium Core i5", 3370, "MHz"));
        pc2.adicionaHardware(1, new HardwareBasico("Memória RAM", 16, "GB"));
        pc2.adicionaHardware(2, new HardwareBasico("HD", 1, "TB"));
        pc2.adicionaSistemaOperacional(new SistemaOperacional("Windows 8", 64));
        pc2.adicionaMemoriaUSB(new MemoriaUSB("Pen-drive", 32));

        Computador pc3 = new Computador("Dell", (float)(precoBase + 5678));
        pc3.adicionaHardware(0, new HardwareBasico("Pentium Core i7", 4500, "MHz"));
        pc3.adicionaHardware(1, new HardwareBasico("Memória RAM", 32, "GB"));
        pc3.adicionaHardware(2, new HardwareBasico("HD", 2, "TB"));
        pc3.adicionaSistemaOperacional(new SistemaOperacional("Windows 10", 64));
        pc3.adicionaMemoriaUSB(new MemoriaUSB("HD Externo", 1000));

        System.out.println("Olá! Bem-vindo à PC Mania.");
        System.out.println("Digite seu nome: ");
        String nome = entrada.nextLine();
        System.out.println("Digite seu CPF: ");
        String cpf = entrada.nextLine();

        Cliente cliente = new Cliente(nome, cpf);

        int opcao;

        do {
            System.out.println("Promoções Imperdíveis!");
            pc1.mostraPCConfigs();
            pc2.mostraPCConfigs();
            pc3.mostraPCConfigs();

            System.out.println("Digite o código do PC que deseja comprar (1 a 3) ou 0 para finalizar: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    cliente.adicionarComputador(pc1);
                    break;
                case 2:
                    cliente.adicionarComputador(pc2);
                    break;
                case 3:
                    cliente.adicionarComputador(pc3);
                    break;
                case 0:
                    System.out.println("Finalizando a compra...");
                    break;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
                    break;
            }
        } while (opcao != 0);

        cliente.mostraInformacoes();

        ProcessarPedido.enviarPedido();

        entrada.close();
    }
}