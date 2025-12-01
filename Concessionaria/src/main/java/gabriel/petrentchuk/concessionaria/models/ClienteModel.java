package gabriel.petrentchuk.concessionaria.models;

import gabriel.petrentchuk.concessionaria.beans.ClienteBean;
import java.sql.*;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class ClienteModel {

    // CREATE
    public static void create(ClienteBean c, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
            "INSERT INTO clientes (idCliente, cpf, nome, cidade, uf, telefone) VALUES (?,?,?,?,?,?)"
        );
        st.setInt(1, c.getIdCliente());
        st.setString(2, c.getCpf());
        st.setString(3, c.getNome());
        st.setString(4, c.getCidade());
        st.setString(5, c.getUf());
        st.setString(6, c.getTelefone());
        st.executeUpdate();
        st.close();
    }

    // LISTAR TODOS
    public static HashSet<ClienteBean> listAll(Connection con) throws SQLException {
        HashSet<ClienteBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        String sql = "SELECT idCliente, cpf, nome, cidade, uf, telefone FROM clientes";
        ResultSet rs = st.executeQuery(sql);
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(new ClienteBean(
                    rs.getInt("idCliente"),
                    rs.getString("cpf"),
                    rs.getString("nome"),
                    rs.getString("cidade"),
                    rs.getString("uf"), 
                    rs.getString("telefone")));
        }
        if (!encontrou) {
            System.out.println("Nenhum cliente encontrado.");
        }
        rs.close();
        st.close();
        return lista;
    }

    // DELETE
    public static void delete(int idCliente, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement(
            "DELETE FROM clientes WHERE idCliente=?"
        );
        st.setInt(1, idCliente);
        st.executeUpdate();
        st.close();
    }
}