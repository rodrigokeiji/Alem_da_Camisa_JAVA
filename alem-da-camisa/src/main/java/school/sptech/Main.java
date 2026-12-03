package school.sptech;

import school.sptech.exception.BancoDeDadosException;
import school.sptech.exception.ColecionavelInvalidoException;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CamisaDao dao = new CamisaDao();

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== ALÉM DA CAMISA =====");
            System.out.println("1 - Cadastrar camisa");
            System.out.println("2 - Listar camisas");
            System.out.println("3 - Buscar (clube, marca ou temporada)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());

                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> imprimir(dao.listar());
                    case 3 -> imprimir(dao.buscar(ler("Buscar por: ")));
                    case 0 -> System.out.println("Até mais!");
                    default -> System.out.println("Opção inválida");
                }
            } catch (NumberFormatException e) {
                opcao = -1;
                System.out.println("Digite um número válido");
            } catch (ColecionavelInvalidoException | BancoDeDadosException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private static void cadastrar() {
        System.out.println("\n--- Nova camisa ---");

        String clube = ler("Clube ou Seleção: ");
        String temporada = ler("Temporada / Ano: ");
        String marca = ler("Fornecedor / Marca: ");
        Modelo modelo = escolher("Modelo / Tipo", Modelo.values());
        Tamanho tamanho = escolher("Tamanho", Tamanho.values());
        Genero genero = escolher("Gênero / Corte", Genero.values());
        Double preco = lerDouble("Preço: ");
        Integer estoque = lerInteiro("Estoque: ");

        Camisa camisa = new Camisa(clube, temporada, marca, preco, estoque, modelo, tamanho, genero);
        dao.salvar(camisa);

        System.out.println("Camisa cadastrada com id " + camisa.getId());
    }

    private static void imprimir(List<Camisa> camisas) {
        if (camisas.isEmpty()) {
            System.out.println("Nenhuma camisa encontrada");
            return;
        }

        for (Camisa camisa : camisas) {
            System.out.println(camisa);
        }
    }

    private static <E extends Enum<E>> E escolher(String titulo, E[] opcoes) {
        System.out.println(titulo + ":");
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println("  " + (i + 1) + " - " + opcoes[i]);
        }

        try {
            int numero = Integer.parseInt(ler("Escolha: ").trim());
            return opcoes[numero - 1];
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            throw new ColecionavelInvalidoException(titulo + " inválido");
        }
    }

    private static String ler(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    private static Double lerDouble(String mensagem) {
        try {
            return Double.parseDouble(ler(mensagem).replace(",", "."));
        } catch (NumberFormatException e) {
            throw new ColecionavelInvalidoException("Preço inválido");
        }
    }

    private static Integer lerInteiro(String mensagem) {
        try {
            return Integer.parseInt(ler(mensagem).trim());
        } catch (NumberFormatException e) {
            throw new ColecionavelInvalidoException("Número inválido");
        }
    }
}
