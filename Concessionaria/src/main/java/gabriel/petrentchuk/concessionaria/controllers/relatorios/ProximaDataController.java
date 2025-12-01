package gabriel.petrentchuk.concessionaria.controllers.relatorios;

import gabriel.petrentchuk.concessionaria.beans.relatorios.ProximaDataBean;
import gabriel.petrentchuk.concessionaria.models.relatorios.ProximaDataModel;

import java.time.LocalDate;
import java.sql.SQLException;

/**
 *
 * @author Gabriel
 */

public class ProximaDataController {

    private final ProximaDataModel model;

    public ProximaDataController(ProximaDataModel model) {
        this.model = model;
    }

    public void listarProximaDataServico(LocalDate data, String nomeServico) {
        try {
            ProximaDataBean bean = model.getProximaDataServico(data, nomeServico);
            if (bean != null) {
                System.out.println("Proximo atendimento de " + nomeServico + " apos " + data + ": " + bean.getProxData());
            } else {
                System.out.println("Nao ha atendimentos de " + nomeServico + " apos a data informada.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao consultar proxima data de serviço: " + e.getMessage());
        }
    }
}
