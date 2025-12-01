package gabriel.petrentchuk.concessionaria.models.relatorios;

import gabriel.petrentchuk.concessionaria.beans.relatorios.ProximaDataBean;
import gabriel.petrentchuk.concessionaria.database.Conexao;

import java.sql.*;
import java.time.LocalDate;

/**
 *
 * @author Gabriel
 */

public class ProximaDataModel {

    public ProximaDataBean getProximaDataServico(LocalDate data, String nomeServico) throws SQLException {
        String sql = """
            SELECT MIN(a1.data_atendimento) AS data_proximo_atendimento
            FROM Atendimentos a1
            WHERE a1.data_atendimento > ? 
            AND a1.idServicoOferecido IN (
                SELECT idServicoOferecido 
                FROM servicos_oferecidos 
                WHERE idServico IN (
                    SELECT s.idServico 
                    FROM Servicos s 
                    WHERE s.nome = ?
                )
            )
        """;

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(data));
            stmt.setString(2, nomeServico);

            ResultSet rs = stmt.executeQuery();

            if (rs.next() && rs.getDate("data_proximo_atendimento") != null) {
                return new ProximaDataBean(rs.getDate("data_proximo_atendimento").toLocalDate());
            } else {
                return null;
            }
        }
    }
}
