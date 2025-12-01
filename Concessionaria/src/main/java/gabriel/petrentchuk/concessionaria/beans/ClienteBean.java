package gabriel.petrentchuk.concessionaria.beans;

/**
 *
 * @author Gabriel
 */

public class ClienteBean {

    private int idCliente;
    private String cpf;
    private String nome;
    private String cidade;
    private String uf;
    private String telefone;

    public ClienteBean() {}
    
    public ClienteBean(int idCliente, String cpf, String nome, String cidade, String uf, String telefone) {
        this.idCliente = idCliente;
        this.cpf = cpf;
        this.nome = nome;
        this.cidade = cidade;
        this.uf = uf;
        this.telefone = telefone;
    }

    // GETTERS E SETTERS
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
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

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    // TO STRING
    @Override
    public String toString() {
        return "Cliente { " +
                "idCliente=" + idCliente +
                ", cpf=" + cpf +
                ", nome='" + nome + '\'' +
                ", cidade='" + cidade + '\'' +
                ", uf='" + uf + '\'' +
                ", telefone='" + telefone + '\'' +
                " }";
    }
}