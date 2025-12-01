package gabriel.petrentchuk.concessionaria.controllers.relatorios;

import gabriel.petrentchuk.concessionaria.beans.relatorios.VendaValorMesBean;
import gabriel.petrentchuk.concessionaria.models.relatorios.VendaValorMesModel;

import java.util.List;

/**
 *
 * @author Gabriel
 */

public class VendaValorMesController {

    private VendaValorMesModel model;

    public VendaValorMesController(VendaValorMesModel model) {
        this.model = model;
    }

    // ========================= CONCESSIONÁRIA =========================
    public List<VendaValorMesBean> listarValorMensalConcessionaria(int idConcessionaria) throws Exception {

        List<VendaValorMesBean> lista = model.getValorMensalConcessionaria(idConcessionaria);

        if (lista.isEmpty()) {
            System.out.println("Nenhum valor encontrado para esta concessionária.");
        }

        return lista;
    }

    // ========================= VENDEDOR =========================
     public List<VendaValorMesBean> listarValorMensalPorVendedor(int idVendedor) throws Exception {

        List<VendaValorMesBean> lista = model.getValorMensalPorVendedor(idVendedor);

        if (lista.isEmpty()) {
            System.out.println("Nenhum valor encontrado para este vendedor.");
        }

        return lista;
    }
}
