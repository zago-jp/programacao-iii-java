import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    public void inserir(Livro livro) throws SQLException {

        String sql = "INSERT INTO livro (titulo, autor, ano) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAno());

            stmt.executeUpdate();
        }
    }

    // A demonstração pode ser repetida sem limitar o cadastro de exemplares reais.
    public void inserirExemplos(List<Livro> livros) throws SQLException {
        String sql = "INSERT INTO livro (titulo, autor, ano) SELECT ?, ?, ? FROM DUAL "
                   + "WHERE NOT EXISTS (SELECT 1 FROM livro WHERE titulo=? AND autor=? AND ano=?)";
        try (Connection conn = Conexao.conectar()) {
            conn.setAutoCommit(false);
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                for (Livro livro : livros) {
                    for (int inicio : new int[] {1, 4}) {
                        stmt.setString(inicio, livro.getTitulo());
                        stmt.setString(inicio + 1, livro.getAutor());
                        stmt.setInt(inicio + 2, livro.getAno());
                    }
                    stmt.executeUpdate();
                }
                conn.commit();
            } catch (SQLException erro) {
                try {
                    conn.rollback();
                } catch (SQLException rollback) {
                    erro.addSuppressed(rollback);
                }
                throw erro;
            }
        }
    }

    public List<Livro> listar() throws SQLException {

        List<Livro> lista = new ArrayList<>();

        String sql = "SELECT * FROM livro";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Livro l = new Livro();
                l.setId(rs.getInt("id"));
                l.setTitulo(rs.getString("titulo"));
                l.setAutor(rs.getString("autor"));
                l.setAno(rs.getInt("ano"));
                lista.add(l);
            }
        }

        return lista;
    }
}