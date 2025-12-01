package gabriel.petrentchuk.concessionaria.models;

import gabriel.petrentchuk.concessionaria.beans.VendedorBean;
import java.sql.*;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */
public class VendedorModel {

    // CREATE
    public static void create(VendedorBean v, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement(
            "INSERT INTO vendedores (idVendedor, cpf, nome, cidade, uf, idConcessionaria) VALUES (?,?,?,?,?,?)"
        );
        st.setInt(1, v.getIdVendedor());
        st.setString(2, v.getCpf());
        st.setString(3, v.getNome());
        st.setString(4, v.getCidade());
        st.setString(5, v.getUf());
        st.setInt(6, v.getIdConcessionaria());
        st.executeUpdate();
        st.close();
    }

    // LISTAR TODOS
    public static HashSet<VendedorBean> listAll(Connection con) throws SQLException {
        HashSet<VendedorBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        String sql = "SELECT idVendedor, cpf, nome, cidade, uf, idConcessionaria FROM vendedores";
        ResultSet rs = st.executeQuery(sql);
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(new VendedorBean(
                    rs.getInt("idVendedor"),
                    rs.getString("cpf"),
                    rs.getString("nome"),
                    rs.getString("cidade"),
                    rs.getString("uf"),
                    rs.getInt("idConcessionaria")
            ));
        }
        if (!encontrou) {
            System.out.println("Nenhum vendedor encontrado.");
        }
        rs.close();
        st.close();
        return lista;
    }

    // DELETE
    public static void delete(int idVendedor, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement(
            "DELETE FROM vendedores WHERE idVendedor=?"
        );
        st.setInt(1, idVendedor);
        st.executeUpdate();
        st.close();
    }
}
