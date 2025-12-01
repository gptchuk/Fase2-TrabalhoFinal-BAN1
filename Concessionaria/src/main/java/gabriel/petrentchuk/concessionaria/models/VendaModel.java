package gabriel.petrentchuk.concessionaria.models;

import gabriel.petrentchuk.concessionaria.beans.VendaBean;
import java.sql.*;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class VendaModel {

    // CREATE
    public static void create(VendaBean v, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
            "INSERT INTO vendas (idVenda, data_venda, idCliente, idVendedor) VALUES (?,?,?,?)"
        );
        st.setInt(1, v.getIdVenda());
        st.setDate(2, Date.valueOf(v.getData_venda()));
        st.setInt(3, v.getIdCliente());
        st.setInt(4, v.getIdVendedor());
        st.executeUpdate();
        st.close();
    }

    // LISTAR TODOS
    public static HashSet<VendaBean> listAll(Connection con) throws SQLException {
        HashSet<VendaBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        String sql = "SELECT idVenda, data_venda, idCliente, idVendedor FROM vendas";
        ResultSet rs = st.executeQuery(sql);
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(new VendaBean(
                    rs.getInt("idVenda"),
                    rs.getDate("data_venda").toLocalDate(),
                    rs.getInt("idCliente"),
                    rs.getInt("idVendedor")
            ));
        }
        if (!encontrou) {
            System.out.println("Nenhuma venda encontrada.");
        }
        rs.close();
        st.close();
        return lista;
    }

    // DELETE
    public static void delete(int idVenda, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement(
            "DELETE FROM vendas WHERE idVenda=?"
        );
        st.setInt(1, idVenda);
        st.executeUpdate();
        st.close();
    }
}
