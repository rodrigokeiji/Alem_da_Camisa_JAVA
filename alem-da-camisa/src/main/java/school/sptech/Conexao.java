package school.sptech;

import school.sptech.exception.BancoDeDadosException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/alem_da_camisa";
    private static final String USUARIO = "03261044_public";
    private static final String SENHA = "sptech@03261044";

    public static Connection getConexao() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            throw new BancoDeDadosException("Não foi possível conectar ao banco", e);
        }
    }
}
