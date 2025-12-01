package gabriel.petrentchuk.concessionaria.models;

import gabriel.petrentchuk.concessionaria.beans.ServicoOferecidoBean;
import java.sql.*;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class ServicoOferecidoModel {

    // CREATE
    public static void create(ServicoOferecidoBean so, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
            "INSERT INTO servicos_oferecidos (idServicoOferecido, idConcessionaria, idServico) VALUES (?,?,?)"
        );
        st.setInt(1, so.getIdServicoOferecido());
        st.setInt(2, so.getIdConcessionaria());
        st.setInt(3, so.getIdServico());
        st.executeUpdate();
        st.close();
    }

    // LISTAR TODOS
    public static HashSet<ServicoOferecidoBean> listAll(Connection con) throws SQLException {
        HashSet<ServicoOferecidoBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        String sql = "SELECT idServicoOferecido, idConcessionaria, idServico FROM servicos_oferecidos";
        ResultSet rs = st.executeQuery(sql);
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(new ServicoOferecidoBean(
                    rs.getInt("idServicoOferecido"),
                    rs.getInt("idConcessionaria"),
                    rs.getInt("idServico")
            ));
        }
        if (!encontrou) {
            System.out.println("Nenhum servico oferecido encontrado.");
        }
        rs.close();
        st.close();
        return lista;
    }

    // DELETE
    public static void delete(int idServicoOferecido, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
            "DELETE FROM servicos_oferecidos WHERE idServicoOferecido=?"
        );

        st.setInt(1, idServicoOferecido);
        st.executeUpdate();
        st.close();
    }
}
