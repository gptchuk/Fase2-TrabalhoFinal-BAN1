package gabriel.petrentchuk.concessionaria.models;

import gabriel.petrentchuk.concessionaria.beans.ConcessionariaBean;
import java.sql.*;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class ConcessionariaModel {

    // CREATE
    public static void create(ConcessionariaBean c, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
            "INSERT INTO concessionarias (idConcessionaria, nome, cidade, uf) VALUES (?,?,?,?)"
        );

        st.setInt(1, c.getIdConcessionaria());
        st.setString(2, c.getNome());
        st.setString(3, c.getCidade());
        st.setString(4, c.getUf());

        st.executeUpdate();
        st.close();
    }

    // LISTAR TODOS
    public static HashSet<ConcessionariaBean> listAll(Connection con) throws SQLException {
        HashSet<ConcessionariaBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
            "SELECT idConcessionaria, nome, cidade, uf FROM concessionarias"
        );
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(
                new ConcessionariaBean(
                    rs.getInt("idConcessionaria"),
                    rs.getString("nome"),
                    rs.getString("cidade"),
                    rs.getString("uf")
                )
            );
        }
        if (!encontrou) {
            System.out.println("Nenhuma concessionaria encontrada.");
        }
        rs.close();
        st.close();
        return lista;
    }

    // DELETE
    public static void delete(int idConcessionaria, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
            "DELETE FROM concessionarias WHERE idConcessionaria=?"
        );

        st.setInt(1, idConcessionaria);
        st.executeUpdate();
        st.close();
    }
}
