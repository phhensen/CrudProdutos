package conexao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ValorEstoque {
    public static BigDecimal valorTotalEstoque() throws SQLException {
        String sql = "SELECT COALESCE(SUM(preco * estoque), 0) AS total FROM produto";
        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getBigDecimal("total") : BigDecimal.ZERO;
        }
    }
}
