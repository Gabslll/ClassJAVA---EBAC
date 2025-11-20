

public class LigarCarro {

    public static void main(String[] args) {

        System.out.println("------------------------");
        Carro carro = new Carro();
        Motor motor = new Motor();
        System.out.println("Adentrando no carro: " + carro.marca() + carro.model() + carro.cor() + carro.tipo());
        System.out.println("Acelerando: " + motor.motor() + motor.torque() + motor.velocidadeMax() + motor.combustivel());
    }
}
