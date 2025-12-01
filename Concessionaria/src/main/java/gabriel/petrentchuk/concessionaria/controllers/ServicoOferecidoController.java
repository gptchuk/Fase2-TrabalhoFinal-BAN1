package gabriel.petrentchuk.concessionaria.controllers;

import gabriel.petrentchuk.concessionaria.beans.ServicoOferecidoBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;
import gabriel.petrentchuk.concessionaria.models.ServicoOferecidoModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class ServicoOferecidoController {

    // CREATE
    public static void create(ServicoOferecidoBean so) {
        try {
            Connection con = Conexao.getConnection();
            ServicoOferecidoModel.create(so, con);
            System.out.println("Servico oferecido registrado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao registrar servico oferecido: " + e.getMessage());
        }
    }

    // LISTAR TODOS
    public static HashSet<ServicoOferecidoBean> listAll() {
        try {
            Connection con = Conexao.getConnection();
            return ServicoOferecidoModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar servicos oferecidos: " + e.getMessage());
            return new HashSet<>();
        }
    }

    // DELETE
    public static void delete(int idServicoOferecido) {
        try {
            Connection con = Conexao.getConnection();
            ServicoOferecidoModel.delete(idServicoOferecido, con);
            System.out.println("Servico oferecido excluido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir servico oferecido: " + e.getMessage());
        }
    }
}
