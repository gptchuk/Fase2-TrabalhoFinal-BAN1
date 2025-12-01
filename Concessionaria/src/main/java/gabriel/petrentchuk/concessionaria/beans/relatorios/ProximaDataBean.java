package gabriel.petrentchuk.concessionaria.beans.relatorios;

import java.time.LocalDate;

/**
 *
 * @author Gabriel
 */

public class ProximaDataBean {
    LocalDate prox_data;
    
    public ProximaDataBean(LocalDate prox_data) {
        this.prox_data = prox_data;
    }
    
    public LocalDate getProxData() {
        return prox_data;
    }

    public void setProxData(LocalDate prox_data) {
        this.prox_data = prox_data;
    }
    
    // TO STRING
    @Override
    public String toString() {
        return "Proximo atendimento apos a data = " +
                prox_data +
                '}';
    }
}
