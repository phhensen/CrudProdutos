package conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BuscarProduto {

    public static Produto buscarPorCodigo(String codigo)
            throws SQLException {

        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto WHERE codigo = ?";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Produto(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("descricao"),
                        rs.getDouble("preco"),
                        rs.getInt("estoque")
                    );
                }
            }
        }

        return null;
    }
}