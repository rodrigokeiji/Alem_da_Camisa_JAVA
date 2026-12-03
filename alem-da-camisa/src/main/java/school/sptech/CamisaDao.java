package school.sptech;

import school.sptech.exception.BancoDeDadosException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CamisaDao {

    private static final String SELECT = "SELECT c.id, cl.nome AS clube, m.nome AS marca, "
            + "c.temporada, c.modelo, c.tamanho, c.genero, c.preco, c.estoque "
            + "FROM camisa c "
            + "JOIN clube cl ON c.id_clube = cl.id "
            + "JOIN marca m ON c.id_marca = m.id ";

    public void salvar(Camisa camisa) {
        String sql = "INSERT INTO camisa (id_clube, id_marca, temporada, modelo, tamanho, genero, preco, estoque) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao()) {

            int idClube = buscarOuCriar(conn, "clube", camisa.getClube());
            int idMarca = buscarOuCriar(conn, "marca", camisa.getMarca());

            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, idClube);
                ps.setInt(2, idMarca);
                ps.setString(3, camisa.getTemporada());
                ps.setString(4, camisa.getModelo().name());
                ps.setString(5, camisa.getTamanho().name());
                ps.setString(6, camisa.getGenero().name());
                ps.setDouble(7, camisa.getPreco());
                ps.setInt(8, camisa.getEstoque());
                ps.executeUpdate();

                try (ResultSet chaves = ps.getGeneratedKeys()) {
                    if (chaves.next()) {
                        camisa.setId(chaves.getInt(1));
                    }
                }
            }

        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao salvar a camisa", e);
        }
    }

    public List<Camisa> listar() {
        return consultar(SELECT + "ORDER BY c.id", null);
    }

    public List<Camisa> buscar(String texto) {
        String sql = SELECT + "WHERE cl.nome LIKE ? OR m.nome LIKE ? OR c.temporada LIKE ? ORDER BY c.id";
        return consultar(sql, texto);
    }

    private List<Camisa> consultar(String sql, String texto) {
        List<Camisa> camisas = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (texto != null) {
                for (int i = 1; i <= 3; i++) {
                    ps.setString(i, "%" + texto + "%");
                }
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Camisa camisa = new Camisa(
                            rs.getString("clube"),
                            rs.getString("temporada"),
                            rs.getString("marca"),
                            rs.getDouble("preco"),
                            rs.getInt("estoque"),
                            Modelo.valueOf(rs.getString("modelo")),
                            Tamanho.valueOf(rs.getString("tamanho")),
                            Genero.valueOf(rs.getString("genero")));
                    camisa.setId(rs.getInt("id"));
                    camisas.add(camisa);
                }
            }

        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao consultar as camisas", e);
        }

        return camisas;
    }

    private int buscarOuCriar(Connection conn, String tabela, String nome) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT id FROM " + tabela + " WHERE nome = ?")) {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO " + tabela + " (nome) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nome);
            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                chaves.next();
                return chaves.getInt(1);
            }
        }
    }
}
