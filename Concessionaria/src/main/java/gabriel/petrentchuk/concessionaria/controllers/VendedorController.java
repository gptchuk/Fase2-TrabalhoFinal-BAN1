package gabriel.petrentchuk.concessionaria.controllers;

import gabriel.petrentchuk.concessionaria.beans.VendedorBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;
import gabriel.petrentchuk.concessionaria.models.VendedorModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class VendedorController {

    // CREATE
    public static void create(VendedorBean v) {
        try {
            Connection con = Conexao.getConnection();
            VendedorModel.create(v, con);
            System.out.println("Vendedor inserido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir vendedor: " + e.getMessage());
        }
    }

    // LISTAR TODOS
    public static HashSet<VendedorBean> listAll() {
        try {
            Connection con = Conexao.getConnection();
            return VendedorModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar vendedores: " + e.getMessage());
            return new HashSet<>();
        }
    }

    // DELETE
    public static void delete(int idVendedor) {
        try {
            Connection con = Conexao.getConnection();
            VendedorModel.delete(idVendedor, con);
            System.out.println("Vendedor excluido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir vendedor: " + e.getMessage());
        }
    }
}
