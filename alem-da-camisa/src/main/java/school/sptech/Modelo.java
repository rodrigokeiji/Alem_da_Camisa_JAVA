package school.sptech;

public enum Modelo {

    TITULAR("Titular (Home)", 1.0),
    RESERVA("Reserva (Away)", 1.0),
    TERCEIRA("Terceira (Third)", 1.0),
    GOLEIRO("Goleiro", 1.0),
    TREINO("Treino", 1.0),
    COMEMORATIVA("Comemorativa", 1.2);

    private final String rotulo;
    private final Double multiplicador;

    Modelo(String rotulo, Double multiplicador) {
        this.rotulo = rotulo;
        this.multiplicador = multiplicador;
    }

    public Double getMultiplicador() {
        return multiplicador;
    }

    @Override
    public String toString() {
        return rotulo;
    }
}
