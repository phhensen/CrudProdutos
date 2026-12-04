
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProdutoDAO {

    // 1. Cadastrar produto
    public void inserir(Produto p) throws SQLException {
        String sql = "INSERT INTO produto (codigo, descricao, preco, estoque) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getDescricao());
            ps.setDouble(3, p.getPreco());
            ps.setInt(4, p.getEstoque());
            ps.executeUpdate();
        }
    }

    // 2. Listar todos os produtos
    public List<Produto> listar() throws SQLException {
        List<Produto> produtos = new ArrayList<>();

        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto ORDER BY codigo";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                produtos.add(lerProduto(rs));
            }
        }

        return produtos;
    }

    // 3. Alterar produto
    public int atualizar(Produto p) throws SQLException {
        String sql = "UPDATE produto SET codigo = ?, descricao = ?, "
                   + "preco = ?, estoque = ? WHERE id = ?";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getDescricao());
            ps.setDouble(3, p.getPreco());
            ps.setInt(4, p.getEstoque());
            ps.setInt(5, p.getId());

            return ps.executeUpdate();
        }
    }

    // 4. Excluir produto
    public int excluir(int id) throws SQLException {
        String sql = "DELETE FROM produto WHERE id = ?";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate();
        }
    }

    // 5. Buscar produto pelo código
    public Produto buscarPorCodigo(String codigo) throws SQLException {
        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto WHERE codigo = ?";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return lerProduto(rs);
                }
            }
        }

        return null;
    }

    // 6. Listar produtos com estoque abaixo do limite
    public List<Produto> listarEstoqueBaixo(int limite) throws SQLException {
        List<Produto> produtos = new ArrayList<>();

        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto WHERE estoque < ? ORDER BY estoque ASC";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, limite);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    produtos.add(lerProduto(rs));
                }
            }
        }

        return produtos;
    }

    // 7. Calcular o valor total do estoque
    public BigDecimal valorTotalEstoque() throws SQLException {
        String sql = "SELECT COALESCE(SUM(preco * estoque), 0) "
                   + "AS total FROM produto";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() 
                ? rs.getBigDecimal("total") 
                : BigDecimal.ZERO;
        }
    }

    // 8. Pesquisar produtos pela descrição
    public List<Produto> pesquisarDescricao(String texto) throws SQLException {
        List<Produto> encontrados = new ArrayList<>();

        String termo = texto.trim().toLowerCase(Locale.ROOT);

        for (Produto p : listar()) {
            if (p.getDescricao() != null
                    && p.getDescricao().toLowerCase(Locale.ROOT).contains(termo)) {

                encontrados.add(p);
            }
        }

        return encontrados;
    }

    // Método auxiliar: transforma uma linha do banco em um Produto
    private Produto lerProduto(ResultSet rs) throws SQLException {
        return new Produto(
            rs.getInt("id"),
            rs.getString("codigo"),
            rs.getString("descricao"),
            rs.getDouble("preco"),
            rs.getInt("estoque")
        );
    }
}
