package gabriel.petrentchuk.concessionaria.controllers;

import gabriel.petrentchuk.concessionaria.beans.VeiculoBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;
import gabriel.petrentchuk.concessionaria.models.VeiculoModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;

/**
 *
 * @author Gabriel
 */

public class VeiculoController {

    // CREATE
    public static void create(VeiculoBean v) {
        try {
            Connection con = Conexao.getConnection();
            VeiculoModel.create(v, con);
            System.out.println("Veiculo inserido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir veiculo: " + e.getMessage());
        }
    }

    // LISTAR TODOS
    public static HashSet<VeiculoBean> listAll() {
        try {
            Connection con = Conexao.getConnection();
            return VeiculoModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar veiculos: " + e.getMessage());
            return new HashSet<>();
        }
    }

    // DELETE
    public static void delete(int idVeiculo) {
        try {
            Connection con = Conexao.getConnection();
            VeiculoModel.delete(idVeiculo, con);
            System.out.println("Veiculo excluido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao excluir veiculo: " + e.getMessage());
        }
    }
    
    // LISTAR VEICULOS VENDIDOS
    public static HashSet<VeiculoBean> vendidos() {
        try {
            Connection con = Conexao.getConnection();
            return VeiculoModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar veiculos: " + e.getMessage());
            return new HashSet<>();
        }
    }
    
    // LISTAR VEICULOS SEM VENDAS
    public static HashSet<VeiculoBean> semVendas() {
        try {
            Connection con = Conexao.getConnection();
            return VeiculoModel.listAll(con);
        } catch (SQLException e) {
            System.out.println("Erro ao listar veiculos: " + e.getMessage());
            return new HashSet<>();
        }
    }
}
