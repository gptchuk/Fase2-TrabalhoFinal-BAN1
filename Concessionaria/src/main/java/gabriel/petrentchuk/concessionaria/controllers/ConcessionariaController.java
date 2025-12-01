package gabriel.petrentchuk.concessionaria.controllers;

import gabriel.petrentchuk.concessionaria.beans.ConcessionariaBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;
import gabriel.petrentchuk.concessionaria.models.ConcessionariaModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class ConcessionariaController {

    // CREATE
    public static void create(ConcessionariaBean c) {
        try {
            Connection con = Conexao.getConnection();
            ConcessionariaModel.create(c, con);
            System.out.println("Concessionaria inserida com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir concessionaria: " + e.getMessage());
        }
    }

    // LISTAR TODOS
    public static HashSet<ConcessionariaBean> listAll() {
        try {
            Connection con = Conexao.getConnection();
            return ConcessionariaModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar concessionarias: " + e.getMessage());
            return new HashSet<>();
        }
    }

    // DELETE
    public static void delete(int idConcessionaria) {
        try {
            Connection con = Conexao.getConnection();
            ConcessionariaModel.delete(idConcessionaria, con);
            System.out.println("Concessionaria excluida com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir concessionaria: " + e.getMessage());
        }
    }
}
