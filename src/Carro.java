public class Carro {

    private String modelo;
    private String cor;
    private String tipo;
    private String marca;

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String model() {
        return "RX-7";
    }

    public String cor() {
        return "Verde";
    }

    public String tipo() {
        return "Coupé (duas portas)";
    }

    public String marca() {
        return "Mazda (1978-1985)";
    }
}
