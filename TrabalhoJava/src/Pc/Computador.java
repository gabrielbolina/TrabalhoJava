package Pc;

public class Computador {
    private String marca;
    private float preco;
    private HardwareBasico[] hardwaresBasicos;
    private SistemaOperacional sistema;
    private MemoriaUSB memoriaUSB;

    public Computador(String marca, float preco) {
        this.marca = marca;
        this.preco = preco;
        this.hardwaresBasicos = new HardwareBasico[3];
    }

    public void adicionaHardware(int index, HardwareBasico hardware) {
        this.hardwaresBasicos[index] = hardware;
    }

    public void adicionaSistemaOperacional(SistemaOperacional sistemas) {
        this.sistema = sistemas;
    }

    public void adicionaMemoriaUSB(MemoriaUSB musb) {
        this.memoriaUSB = musb;
    }

    public void mostraPCConfigs() {
        System.out.println("Configurações do Computador:");
        System.out.println("Marca: " + marca);
        System.out.println("Preço: R$" + preco);
        System.out.println("Hardware Básico : ");
        for (int i = 0; i < hardwaresBasicos.length; i++) {
            if (hardwaresBasicos[i] != null) {
                System.out.println("  " + hardwaresBasicos[i].getNome() + " " + hardwaresBasicos[i].getCapacidade() + " " + hardwaresBasicos[i].getUnidade());
            }
        }
        System.out.println("Sistema Operacional: ");
        if (sistema != null) {
            System.out.println("  " + sistema.getNome() + " (" + sistema.getTipo() + " bits)");
        }
        if (memoriaUSB != null) {
            System.out.println("Memória USB: ");
            System.out.println("  " + memoriaUSB.getNome() + " de " + memoriaUSB.getCapacidade() + "GB");
        }
        System.out.println("-------------------------");
    }

    public float getPreco() {
        return preco;
    }
}
