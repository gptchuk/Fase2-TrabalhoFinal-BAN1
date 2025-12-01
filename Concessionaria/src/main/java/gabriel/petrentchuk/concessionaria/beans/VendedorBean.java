package gabriel.petrentchuk.concessionaria.beans;

/**
 *
 * @author Gabriel
 */

public class VendedorBean {

    private int idVendedor;
    private String cpf;
    private String nome;
    private String cidade;
    private String uf;
    private int idConcessionaria;

    public VendedorBean() {
    }

    public VendedorBean(int idVendedor, String cpf, String nome, String cidade, String uf, int idConcessionaria) {
        this.idVendedor = idVendedor;
        this.cpf = cpf;
        this.nome = nome;
        this.cidade = cidade;
        this.uf = uf;
        this.idConcessionaria = idConcessionaria;
    }

    public int getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(int idVendedor) {
        this.idVendedor = idVendedor;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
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
        return "Vendedor {" +
                "idVendedor=" + idVendedor +
                ", cpf=" + cpf +
                ", nome='" + nome + '\'' +
                ", cidade=" + cidade +
                ", uf=" + uf +
                ", idConcessionaria=" + idConcessionaria +
                '}';
    }
}
