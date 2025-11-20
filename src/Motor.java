public class Motor {

    protected String motor;
    private int velMax;
    private int torque;
    private String sistemaCombustivel;
    private float peso;

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public int getVelMax() {
        return velMax;
    }

    public void setVelMax(int velMax) {
        this.velMax = velMax;
    }

    public int getTorque() {
        return torque;
    }

    public void setTorque(int torque) {
        this.torque = torque;
    }

    public String getSistemaCombustivel() {
        return sistemaCombustivel;
    }

    public void setSistemaCombustivel(String sistemaCombustivel) {
        this.sistemaCombustivel = sistemaCombustivel;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public String motor() {
        return "2.3L Rotativo (FB) RWD";
    }

    public int torque() {
        return 112;
    }

    public int velocidadeMax() {
        return 193;
    }

    public String combustivel() {
        return "Carburador - Gasolina";
    }

    public float peso() {
        return 2.194f;
    }
}
