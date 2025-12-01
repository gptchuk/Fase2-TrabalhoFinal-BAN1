package gabriel.petrentchuk.concessionaria.models;

import gabriel.petrentchuk.concessionaria.beans.VeiculoBean;
import java.sql.*;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class VeiculoModel {

    // CREATE
    public static void create(VeiculoBean v, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
            "INSERT INTO veiculos (idVeiculo, ano, modelo, preco, idVenda, idConcessionaria) "
            + "VALUES (?,?,?,?,?,?)"
        );
        st.setInt(1, v.getIdVeiculo());
        st.setInt(2, v.getAno());
        st.setString(3, v.getModelo());
        st.setInt(4, v.getPreco());

        if (v.getIdVenda() != null) {
            st.setInt(5, v.getIdVenda());
        } else {
            st.setNull(5, java.sql.Types.INTEGER);
        }

        st.setInt(6, v.getIdConcessionaria());

        st.executeUpdate();
        st.close();
    }

    // LISTAR TODOS
    public static HashSet<VeiculoBean> listAll(Connection con) throws SQLException {
        HashSet<VeiculoBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        String sql = "SELECT idVeiculo, ano, modelo, preco, idVenda, idConcessionaria FROM veiculos";
        ResultSet rs = st.executeQuery(sql);
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(new VeiculoBean(
                    rs.getInt("idVeiculo"),
                    rs.getInt("ano"),
                    rs.getString("modelo"),
                    rs.getInt("preco"),
                    (Integer) rs.getObject("idVenda"),
                    rs.getInt("idConcessionaria")
            ));
        }
        if (!encontrou) {
            System.out.println("Nenhum veiculo encontrado.");
        }
        rs.close();
        st.close();
        return lista;
    }

    // DELETE
    public static void delete(int idVeiculo, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
            "DELETE FROM veiculos WHERE idVeiculo=?"
        );
        st.setInt(1, idVeiculo);
        st.executeUpdate();
        st.close();
    }
    
    // LISTAR VEICULOS SEM VENDA
    public static HashSet<VeiculoBean> semVenda(Connection con) throws SQLException {
        HashSet<VeiculoBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        String sql = "SELECT idVeiculo, ano, modelo, preco, idVenda, idConcessionaria FROM veiculos WHERE idVenda IS NULL";
        ResultSet rs = st.executeQuery(sql);
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(new VeiculoBean(
                    rs.getInt("idVeiculo"),
                    rs.getInt("ano"),
                    rs.getString("modelo"),
                    rs.getInt("preco"),
                    (Integer) rs.getObject("idVenda"),
                    rs.getInt("idConcessionaria")
            ));
        }
        if (!encontrou) {
            System.out.println("Nenhum veiculo encontrado.");
        }
        rs.close();
        st.close();
        return lista;
    }
    
    // LISTAR VEICULOS VENDIDOS
    public static HashSet<VeiculoBean> vendidos(Connection con) throws SQLException {
        HashSet<VeiculoBean> lista = new HashSet<>();
        Statement st = con.createStatement();
        String sql = "SELECT idVeiculo, ano, modelo, preco, idVenda, idConcessionaria FROM veiculos WHERE idVenda IS NOT NULL";
        ResultSet rs = st.executeQuery(sql);
        boolean encontrou = false;
        while (rs.next()) {
            encontrou = true;
            lista.add(new VeiculoBean(
                    rs.getInt("idVeiculo"),
                    rs.getInt("ano"),
                    rs.getString("modelo"),
                    rs.getInt("preco"),
                    (Integer) rs.getObject("idVenda"),
                    rs.getInt("idConcessionaria")
            ));
        }
        if (!encontrou) {
            System.out.println("Nenhum veiculo encontrado.");
        }
        rs.close();
        st.close();
        return lista;
    }
}
