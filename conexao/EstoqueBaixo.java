package conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstoqueBaixo {
    public static List<Produto> listarEstoqueBaixo(int limite) throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto WHERE estoque < ? ORDER BY estoque ASC";
        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Produto p = new Produto(rs.getInt("id"), rs.getString("codigo"),
                        rs.getString("descricao"), rs.getDouble("preco"), rs.getInt("estoque"));
                    produtos.add(p);
                }
            }
        }
        return produtos;
    }
}
