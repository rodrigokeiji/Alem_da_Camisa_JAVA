package school.sptech;

public class Camisa extends Colecionavel {

    private Modelo modelo;
    private Tamanho tamanho;
    private Genero genero;

    public Camisa(String clube, String temporada, String marca, Double preco, Integer estoque,
                  Modelo modelo, Tamanho tamanho, Genero genero) {
        super(clube, temporada, marca, preco, estoque);
        this.modelo = modelo;
        this.tamanho = tamanho;
        this.genero = genero;
    }

    @Override
    public Double calcularPrecoFinal() {
        return getPreco() * modelo.getMultiplicador();
    }

    public Modelo getModelo() {
        return modelo;
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }

    public Tamanho getTamanho() {
        return tamanho;
    }

    public void setTamanho(Tamanho tamanho) {
        this.tamanho = tamanho;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | %s | %s | Tam: %s | %s | R$ %.2f | Estoque: %d",
                getId(), getClube(), getTemporada(), getMarca(), modelo, tamanho, genero,
                calcularPrecoFinal(), getEstoque());
    }
}
