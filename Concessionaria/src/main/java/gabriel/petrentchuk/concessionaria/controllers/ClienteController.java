package gabriel.petrentchuk.concessionaria.controllers;

import gabriel.petrentchuk.concessionaria.beans.ClienteBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;
import gabriel.petrentchuk.concessionaria.models.ClienteModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class ClienteController {

    // CREATE
    public static void create(ClienteBean c) {
        try {
            Connection con = Conexao.getConnection();
            ClienteModel.create(c, con);
            System.out.println("Cliente inserido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir cliente: " + e.getMessage());
        }
    }

    // LISTAR TODOS
    public static HashSet<ClienteBean> listAll() {
        try {
            Connection con = Conexao.getConnection();
            return ClienteModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
            return new HashSet<>();
        }
    }

    // DELETE
    public static void delete(int idCliente) {
        try {
            Connection con = Conexao.getConnection();
            ClienteModel.delete(idCliente, con);
            System.out.println("Cliente excluido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir cliente: " + e.getMessage());
        }
    }
}
