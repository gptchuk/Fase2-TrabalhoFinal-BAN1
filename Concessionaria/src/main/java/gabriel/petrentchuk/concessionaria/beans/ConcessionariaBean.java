package gabriel.petrentchuk.concessionaria.beans;

/**
 *
 * @author Gabriel
 */

public class ConcessionariaBean {

    private int idConcessionaria;
    private String nome;
    private String cidade;
    private String uf;

    // Construtor vazio (necessário para frameworks e para uso simples)
    public ConcessionariaBean() {
    }

    // Construtor completo
    public ConcessionariaBean(int idConcessionaria, String nome, String cidade, String uf) {
        this.idConcessionaria = idConcessionaria;
        this.nome = nome;
        this.cidade = cidade;
        this.uf = uf;
    }

    public int getIdConcessionaria() {
        return idConcessionaria;
    }

    public void setIdConcessionaria(int idConcessionaria) {
        this.idConcessionaria = idConcessionaria;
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
    
    // TO STRING
    @Override
    public String toString() {
        return "Concessionaria { " +
                "idConcessionaria=" + idConcessionaria +
                ", nome=" + nome +
                ", cidade='" + cidade + '\'' +
                ", uf='" + uf + '\'' +
                " }";
    }
}
