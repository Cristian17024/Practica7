import java.util.Random;

public class SensorPresion extends Sensor {
    private double valorActual;

    public SensorPresion(String modelo, String fabricante, double consumoEnergia) {
        super(modelo, fabricante, consumoEnergia, "hPa");
    }

    @Override
    public double leerValor() {
        Random rand = new Random();
        valorActual = 900.0 + (200.0 * rand.nextDouble());
        System.out.println("Presión valor: " + valorActual + " " + unidadMedida);
        return valorActual;
    }
}
