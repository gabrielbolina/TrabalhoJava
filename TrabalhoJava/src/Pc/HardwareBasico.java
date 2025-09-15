package Pc;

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
}
