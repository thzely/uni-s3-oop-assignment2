package gerenciamentocomputadores;

public class Processador {
    private String modelo;
    private String frequencia;

    public Processador(String modelo, String frequencia) {
        this.modelo = modelo;
        this.frequencia = frequencia;
    }

    public Processador() {
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(String frequencia) {
        this.frequencia = frequencia;
    }
    
    
}
