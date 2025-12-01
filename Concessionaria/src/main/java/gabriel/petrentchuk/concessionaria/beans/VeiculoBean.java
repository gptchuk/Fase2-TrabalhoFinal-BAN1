package gabriel.petrentchuk.concessionaria.beans;

/**
 *
 * @author Gabriel
 */

public class VeiculoBean {

    private int idVeiculo;
    private int ano;
    private String modelo;
    private int preco;
    private Integer idVenda;          // FK opcional --> pode ser null
    private int idConcessionaria;     // FK obrigatório

    public VeiculoBean() {
    }

    public VeiculoBean(int idVeiculo, int ano, String modelo, int preco, Integer idVenda, int idConcessionaria) {
        this.idVeiculo = idVeiculo;
        this.ano = ano;
        this.modelo = modelo;
        this.preco = preco;
        this.idVenda = idVenda; // pode ser null
        this.idConcessionaria = idConcessionaria;
    }

    public int getIdVeiculo() {
        return idVeiculo;
    }

    public void setIdVeiculo(int idVeiculo) {
        this.idVeiculo = idVeiculo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getPreco() {
        return preco;
    }

    public void setPreco(int preco) {
        this.preco = preco;
    }

    public Integer getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(Integer idVenda) {
        this.idVenda = idVenda;
    }

    public int getIdConcessionaria() {
        return idConcessionaria;
    }

    public void setIdConcessionaria(int idConcessionaria) {
        this.idConcessionaria = idConcessionaria;
    }

    
    // TO STRING
    @Override
    public String toString() {
        return "Veiculo {" +
                "idVeiculo=" + idVeiculo +
                ", ano=" + ano +
                ", modelo='" + modelo + '\'' +
                ", preco=" + preco +
                ", idVenda=" + idVenda +
                ", idConcessionaria=" + idConcessionaria +
                '}';
    }
}
