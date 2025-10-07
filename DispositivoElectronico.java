public class DispositivoElectronico {
    private String modelo;
    private String fabricante;
    private double consumoEnergia;
    private boolean encendido;

    public DispositivoElectronico(String modelo, String fabricante, double consumoEnergia) {
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.consumoEnergia = consumoEnergia;
        this.encendido = false;
    }

    public void encender() {
        System.out.println(modelo + " encendido.");
        encendido = true;
    }

    public void apagar() {
        System.out.println(modelo + " apagado.");
        encendido = false;
    }

    public String obtenerEstado() {
        return "Modelo: " + modelo + " | Fabricante: " + fabricante +
                " | Consumo: " + consumoEnergia + "W | Estado: " +
                (encendido ? "Encendido" : "Apagado");
    }
}
