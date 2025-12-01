package gabriel.petrentchuk.concessionaria.models;

import gabriel.petrentchuk.concessionaria.beans.AtendimentoBean;
import java.sql.*;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class AtendimentoModel {

    // CREATE
    public static void create(AtendimentoBean a, Connection con) throws SQLException {
        String sql = "INSERT INTO atendimentos (idAtendimento, data_atendimento, observacoes, idCliente, idServicoOferecido) "
                   + "VALUES (?,?,?,?,?)";

        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1, a.getIdAtendimento());
        st.setDate(2, Date.valueOf(a.getDataAtendimento()));
        st.setString(3, a.getObservacoes());
        st.setInt(4, a.getIdCliente());
        st.setInt(5, a.getIdServicoOferecido());

        st.executeUpdate();
        st.close();
    }

    // LISTAR TODOS
    public static HashSet<AtendimentoBean> listAll(Connection con) throws SQLException {
        HashSet<AtendimentoBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM atendimentos");
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            AtendimentoBean a = new AtendimentoBean(
                    rs.getInt("idAtendimento"),
                    rs.getDate("data_atendimento").toLocalDate(),
                    rs.getString("observacoes"),
                    rs.getInt("idCliente"),
                    rs.getInt("idServicoOferecido")
            );
            lista.add(a);
        }
        if (!encontrou) {
            System.out.println("Nenhum atendimento encontrado.");
        }
        rs.close();
        st.close();
        return lista;
    }

    // DELETE
    public static void delete(int id, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
                "DELETE FROM atendimentos WHERE idAtendimento=?"
        );

        st.setInt(1, id);
        st.executeUpdate();
        st.close();
    }
}
