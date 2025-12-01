package gabriel.petrentchuk.concessionaria.controllers;

import gabriel.petrentchuk.concessionaria.beans.ServicoBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;
import gabriel.petrentchuk.concessionaria.models.ServicoModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class ServicoController {

    // CREATE
    public static void create(ServicoBean s) {
        try {
            Connection con = Conexao.getConnection();
            ServicoModel.create(s, con);
            System.out.println("Servico inserido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir servico: " + e.getMessage());
        }
    }

    // LISTAR TODOS
    public static HashSet<ServicoBean> listAll() {
        try {
            Connection con = Conexao.getConnection();
            return ServicoModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar servicos: " + e.getMessage());
            return new HashSet<>();
        }
    }

    // DELETE
    public static void delete(int idServico) {
        try {
            Connection con = Conexao.getConnection();
            ServicoModel.delete(idServico, con);
            System.out.println("Servico excluido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir servico: " + e.getMessage());
        }
    }
}
