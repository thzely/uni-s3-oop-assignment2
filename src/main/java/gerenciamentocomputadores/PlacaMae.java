package gerenciamentocomputadores;

public class PlacaMae {
    private String modelo;
    private String marca;

    public PlacaMae(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
    }

    public PlacaMae() {
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    
}
