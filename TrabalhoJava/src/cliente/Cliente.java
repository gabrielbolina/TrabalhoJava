package cliente;

import Pc.Computador;

public class Cliente {
    private String nome;
    private String cpf;
    private Computador[] computadores;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.computadores = new Computador[20];
    }

    public void adicionarComputador(Computador pc) {
        for (int i = 0; i < computadores.length; i++) {
            if (computadores[i] == null) {
                this.computadores[i] = pc;
                System.out.println("PC adicionado ao carrinho!");
                return;
            }
        }
        System.out.println("Carrinho cheio. Não é possível adicionar mais PCs.");
    }//adiciona ate 20 promoçoes ao "carrinho"

    public float calculaTotalCompra() {
        float total = 0;
        for (int i = 0; i < computadores.length; i++) {//.legth (para saber qual o limite maximo da array)
            if (computadores[i] != null) {
                total += this.computadores[i].getPreco();
            }
        }
        return total;
    }

    public void mostraInformacoes() {
        System.out.println("Informações do Cliente :");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("PCs Comprados: ");
        boolean temPC = false;
        for (int i = 0; i < computadores.length; i++) {
            if (computadores[i] != null) {
                this.computadores[i].mostraPCConfigs();
                temPC = true;
            }
        }
        if (!temPC) {
            System.out.println("Nenhum PC foi comprado.");
        }
        System.out.println("Total da compra: R$" + calculaTotalCompra());
        System.out.println("------------------------------");
    }
}