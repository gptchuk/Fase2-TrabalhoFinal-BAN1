package gabriel.petrentchuk.concessionaria.controllers;

import gabriel.petrentchuk.concessionaria.beans.VendaBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;
import gabriel.petrentchuk.concessionaria.models.VendaModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class VendaController {

    // CREATE
    public static void create(VendaBean v) {
        try {
            Connection con = Conexao.getConnection();
            VendaModel.create(v, con);
            System.out.println("Venda inserida com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir venda: " + e.getMessage());
        }
    }

    // LISTAR TODOS
    public static HashSet<VendaBean> listAll() {
        try {
            Connection con = Conexao.getConnection();
            return VendaModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar vendas: " + e.getMessage());
            return new HashSet<>();
        }
    }

    // DELETE
    public static void delete(int idVenda) {
        try {
            Connection con = Conexao.getConnection();
            VendaModel.delete(idVenda, con);
            System.out.println("Venda excluida com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir venda: " + e.getMessage());
        }
    }
}
