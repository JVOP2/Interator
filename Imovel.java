public class Imovel {
    private String tipo;
    private String endereco;
    private double valor;

    public Imovel(String tipo, String endereco, double valor) {
        this.tipo = tipo;
        this.endereco = endereco;
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return tipo + " - " + endereco + " (R$ " + valor + ")";
    }
}

