import java.util.Random;

public class SensorTemperatura extends Sensor {
    private double valorActual;
    public SensorTemperatura(String modelo, String fabricante, double consumoEnergia) {
        super(modelo, fabricante, consumoEnergia, "°C");
    }

    @Override
    public double leerValor() {
        Random rand = new Random();
        valorActual = 20.0 + (15.0 * rand.nextDouble());
        System.out.println("Temperatura valor: " + valorActual + " " + unidadMedida);
        return valorActual;
    }
}
