import java.util.Random;

public class SensorAceleracion extends Sensor {
    private double valorEjeX;
    private double valorEjeY;
    private double valorEjeZ;

    public SensorAceleracion(String modelo, String fabricante, double consumoEnergia) {
        super(modelo, fabricante, consumoEnergia, "m/s²");
    }

    @Override
    public double leerValor() {
        Random rand = new Random();
        valorEjeX = -5 + (10 * rand.nextDouble());
        valorEjeY = -5 + (10 * rand.nextDouble());
        valorEjeZ = -5 + (10 * rand.nextDouble());
        double magnitud = Math.sqrt(valorEjeX * valorEjeX + valorEjeY * valorEjeY + valorEjeZ * valorEjeZ);
        System.out.println("Aceleracion X=" + valorEjeX + " Y=" + valorEjeY + " Z=" + valorEjeZ);
        System.out.println("Resultado: " + magnitud + " " + unidadMedida);
        return magnitud;
    }
}
