package gabriel.petrentchuk.concessionaria.beans;

import java.time.LocalDate;

/**
 *
 * @author Gabriel
 */

public class VendaBean {

    private int idVenda;
    private LocalDate data_venda;
    private int idCliente;
    private int idVendedor;

    public VendaBean() {
    }

    public VendaBean(int idVenda, LocalDate data_venda, int idCliente, int idVendedor) {
        this.idVenda = idVenda;
        this.data_venda = data_venda;
        this.idCliente = idCliente;
        this.idVendedor = idVendedor;
    }

    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public LocalDate getData_venda() {
        return data_venda;
    }

    public void setData_venda(LocalDate data_venda) {
        this.data_venda = data_venda;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(int idVendedor) {
        this.idVendedor = idVendedor;
    }

    // TO STRING
    @Override
    public String toString() {
        return "Venda {" +
                "idVenda=" + idVenda +
                ", data_venda=" + data_venda +
                ", idCliente=" + idCliente +
                ", idVendedor=" + idVendedor +
                '}';
    }
}
