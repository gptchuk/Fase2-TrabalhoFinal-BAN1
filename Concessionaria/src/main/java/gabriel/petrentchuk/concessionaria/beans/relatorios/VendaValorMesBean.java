package gabriel.petrentchuk.concessionaria.beans.relatorios;

/**
 *
 * @author Gabriel
 */

public class VendaValorMesBean {
    int valor_total;
    private int data_venda;
    
    public VendaValorMesBean() {
    }
    public VendaValorMesBean(int data_venda, int valor_total) {
        this.valor_total = valor_total;
        this.data_venda = data_venda;
    }

    public int getValor_total() {
        return valor_total;
    }

    public void setValor_total(int valor_total) {
        this.valor_total = valor_total;
    }

    public int getData_venda() {
        return data_venda;
    }

    public void setData_venda(int data_venda) {
        this.data_venda = data_venda;
    }
    
    // TO STRING
    @Override
    public String toString() {
        return "Valor total por mes {" +
                "mes=" + data_venda +
                ", valor_total=" + valor_total +
                '}';
    }
}
