package school.sptech;

public enum Genero {

    MASCULINO("Masculino"),
    FEMININO("Feminino"),
    INFANTIL("Infantil");

    private final String rotulo;

    Genero(String rotulo) {
        this.rotulo = rotulo;
    }

    @Override
    public String toString() {
        return rotulo;
    }
}
