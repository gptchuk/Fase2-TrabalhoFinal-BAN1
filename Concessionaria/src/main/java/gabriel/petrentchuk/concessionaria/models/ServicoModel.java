package gabriel.petrentchuk.concessionaria.models;

import gabriel.petrentchuk.concessionaria.beans.ServicoBean;
import java.sql.*;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class ServicoModel {

    // CREATE
    public static void create(ServicoBean s, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement(
            "INSERT INTO servicos (idServico, nome, descricao) VALUES (?,?,?)"
        );
        st.setInt(1, s.getIdServico());
        st.setString(2, s.getNome());
        st.setString(3, s.getDescricao());
        st.executeUpdate();
        st.close();
    }

    // LISTAR TODOS
    public static HashSet<ServicoBean> listAll(Connection con) throws SQLException {
        HashSet<ServicoBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        String sql = "SELECT idServico, nome, descricao FROM servicos";
        ResultSet rs = st.executeQuery(sql);
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(new ServicoBean(
                rs.getInt("idServico"),
                rs.getString("nome"),
                rs.getString("descricao")
            ));
        }
        if (!encontrou) {
            System.out.println("Nenhum servico encontrado.");
        }
        rs.close();
        st.close();
        return lista;
    }

    // DELETE
    public static void delete(int id, Connection con) throws SQLException {
        PreparedStatement st;
        st = con.prepareStatement(
            "DELETE FROM servicos WHERE idServico=?"
        );
        st.setInt(1, id);
        st.executeUpdate();
        st.close();
    }
}
