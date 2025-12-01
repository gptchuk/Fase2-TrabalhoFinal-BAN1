package gabriel.petrentchuk.concessionaria.models.relatorios;

import gabriel.petrentchuk.concessionaria.beans.relatorios.VendaValorMesBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;

import java.sql.*;
import java.util.*;

/**
 *
 * @author Gabriel
 */

public class VendaValorMesModel {

    // ======================= VALOR TOTAL POR CONCESSIONÁRIA ==========================
    public List<VendaValorMesBean> getValorMensalConcessionaria(int idConcessionaria) throws SQLException {
        List<VendaValorMesBean> lista = new ArrayList<>();

        String sql = """
            SELECT
            EXTRACT(MONTH FROM v2.data_venda) AS mes,
            SUM(v1.preco) AS valor_total
            FROM Veiculos v1
            JOIN Vendas v2 ON v1.idVenda = v2.idVenda
            JOIN Concessionarias c ON c.idConcessionaria = v1.idConcessionaria
            WHERE v1.idVenda IS NOT NULL
            AND v1.idConcessionaria = ?
            GROUP BY mes
            ORDER BY mes;
        """;

        try (Connection con = Conexao.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, idConcessionaria);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                VendaValorMesBean bean = new VendaValorMesBean(
                    rs.getInt("mes"),
                    rs.getInt("valor_total")
                );
                lista.add(bean);
            }
        }
        return lista;
    }

    // ======================= VALOR TOTAL POR VENDEDOR ==========================
    public List<VendaValorMesBean> getValorMensalPorVendedor(int idVendedor) throws SQLException {
        List<VendaValorMesBean> lista = new ArrayList<>();

        String sql = """
            SELECT
            EXTRACT(MONTH FROM v2.data_venda) AS mes,
            SUM(v1.preco) AS valor_total
            FROM Veiculos v1
            JOIN Vendas v2 ON v1.idVenda = v2.idVenda
            JOIN Vendedores v3 ON v3.idVendedor = v2.idVendedor
            WHERE v1.idVenda IS NOT NULL
            AND v3.idVendedor = ?
            GROUP BY mes
            ORDER BY mes;
        """;

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, idVendedor);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                VendaValorMesBean bean = new VendaValorMesBean(
                    rs.getInt("mes"),
                    rs.getInt("valor_total")
                );
                lista.add(bean);
            }
        }
        return lista;
    }
}
