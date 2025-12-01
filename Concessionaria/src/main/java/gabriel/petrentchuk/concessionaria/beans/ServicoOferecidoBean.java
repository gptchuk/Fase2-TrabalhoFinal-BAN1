package gabriel.petrentchuk.concessionaria.beans;

/**
 *
 * @author Gabriel
 */

public class ServicoOferecidoBean {

    private int idServicoOferecido;
    private int idConcessionaria;
    private int idServico;

    public ServicoOferecidoBean() {
    }

    public ServicoOferecidoBean(int idServicoOferecido, int idConcessionaria, int idServico) {
        this.idServicoOferecido = idServicoOferecido;
        this.idConcessionaria = idConcessionaria;
        this.idServico = idServico;
    }

    public int getIdServicoOferecido() {
        return idServicoOferecido;
    }

    public void setIdServicoOferecido(int idServicoOferecido) {
        this.idServicoOferecido = idServicoOferecido;
    }

    public int getIdConcessionaria() {
        return idConcessionaria;
    }

    public void setIdConcessionaria(int idConcessionaria) {
        this.idConcessionaria = idConcessionaria;
    }

    public int getIdServico() {
        return idServico;
    }

    public void setIdServico(int idServico) {
        this.idServico = idServico;
    }

    // TO STRING
    @Override
    public String toString() {
        return "Servico Oferecido {" +
                "idServicoOferecido=" + idServicoOferecido +
                ", idConcessionaria=" + idConcessionaria +
                ", idServico=" + idServico +
                '}';
    }
}
