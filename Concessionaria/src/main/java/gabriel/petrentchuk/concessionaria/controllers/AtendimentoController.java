package gabriel.petrentchuk.concessionaria.controllers;

import gabriel.petrentchuk.concessionaria.beans.AtendimentoBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;
import gabriel.petrentchuk.concessionaria.models.AtendimentoModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class AtendimentoController {

    // CREATE
    public static void create(AtendimentoBean a) {
        try {
            Connection con = Conexao.getConnection();
            AtendimentoModel.create(a, con);
            System.out.println("Atendimento registrado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao registrar atendimento: " + e.getMessage());
        }
    }

    // LISTAR TODOS
    public static HashSet<AtendimentoBean> listAll() {
        try {
            Connection con = Conexao.getConnection();
            return AtendimentoModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar atendimentos: " + e.getMessage());
            return new HashSet<>();
        }
    }

    // DELETE
    public static void delete(int id) {
        try {
            Connection con = Conexao.getConnection();
            AtendimentoModel.delete(id, con);
            System.out.println("Atendimento excluido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir atendimento: " + e.getMessage());
        }
    }
}
