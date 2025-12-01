package gabriel.petrentchuk.concessionaria.beans;

import java.time.LocalDate;

/**
 *
 * @author Gabriel
 */

public class AtendimentoBean {

    private int idAtendimento;
    private LocalDate dataAtendimento;
    private String observacoes;
    private int idCliente;
    private int idServicoOferecido;

    public AtendimentoBean() {}

    public AtendimentoBean(int idAtendimento, LocalDate dataAtendimento, String observacoes,
                           int idCliente, int idServicoOferecido) {
        this.idAtendimento = idAtendimento;
        this.dataAtendimento = dataAtendimento;
        this.observacoes = observacoes;
        this.idCliente = idCliente;
        this.idServicoOferecido = idServicoOferecido;
    }

    public int getIdAtendimento() {
        return idAtendimento;
    }

    public void setIdAtendimento(int id) {
        this.idAtendimento = id;
    }

    public LocalDate getDataAtendimento() {
        return dataAtendimento;
    }

    public void setDataAtendimento(LocalDate data) {
        this.dataAtendimento = data;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdServicoOferecido() {
        return idServicoOferecido;
    }

    public void setIdServicoOferecido(int idSO) {
        this.idServicoOferecido = idSO;
    }
    
    // TO STRING
    @Override
    public String toString() {
        return "Atendimento { " +
                "idAtendimento=" + idAtendimento +
                ", data_atendimento=" + dataAtendimento +
                ", observacoes='" + observacoes + '\'' +
                ", idCliente='" + idCliente + '\'' +
                ", idServicoOferecido='" + idServicoOferecido + '\'' +
                " }";
    }
}
