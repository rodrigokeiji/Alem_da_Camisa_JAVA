package school.sptech;

import school.sptech.exception.ColecionavelInvalidoException;

public abstract class Colecionavel {

    private Integer id;
    private String clube;
    private String temporada;
    private String marca;
    private Double preco;
    private Integer estoque;

    public Colecionavel(String clube, String temporada, String marca, Double preco, Integer estoque) {
        if (clube == null || clube.isBlank()) {
            throw new ColecionavelInvalidoException("Clube ou Seleção é obrigatório");
        }

        if (temporada == null || temporada.isBlank()) {
            throw new ColecionavelInvalidoException("Temporada é obrigatória");
        }

        if (marca == null || marca.isBlank()) {
            throw new ColecionavelInvalidoException("Marca é obrigatória");
        }

        if (preco == null || preco <= 0) {
            throw new ColecionavelInvalidoException("Preço deve ser maior que zero");
        }

        if (estoque == null || estoque < 0) {
            throw new ColecionavelInvalidoException("Estoque não pode ser negativo");
        }

        this.clube = clube.trim();
        this.temporada = temporada.trim();
        this.marca = marca.trim();
        this.preco = preco;
        this.estoque = estoque;
    }

    public abstract Double calcularPrecoFinal();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getClube() {
        return clube;
    }

    public void setClube(String clube) {
        this.clube = clube;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        this.temporada = temporada;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}
