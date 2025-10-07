import java.util.ArrayList;

public class SistemaMonitoreo {
    public static void main(String[] args) {
        ArrayList<Sensor> listaSensores = new ArrayList<>();

        listaSensores.add(new SensorTemperatura("TMP1", "Siemens", 1.5));
        listaSensores.add(new SensorTemperatura("TMP2", "LG", 1.3));
        listaSensores.add(new SensorPresion("PRS1", "Bosch", 2.1));
        listaSensores.add(new SensorPresion("PRS2", "Sony", 1.8));
        listaSensores.add(new SensorAceleracion("ACC1", "Intel", 2.5));
        listaSensores.add(new SensorAceleracion("ACC2", "Samsung", 2.3));

        for (Sensor s : listaSensores) {
            System.out.println("\n");
            System.out.println(s.obtenerEstado());
            s.encender();
            s.calibrar();
            double lectura = s.leerValor();
            System.out.println("Lectura obtenida: " + lectura + " " + s.unidadMedida);
        }
    }
}
