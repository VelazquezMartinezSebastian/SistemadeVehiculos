public class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    public static int totalVehiculos = 0;

    public void Vehiculo() {
    }

    public Vehiculo(String marca, String modelo, int anio, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        totalVehiculos++;
    }

}