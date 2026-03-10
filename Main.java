public class Main {

    public static void main(String[] args) {
        PedirDatos pd = new PedirDatos();
        int opcion;
        
        System.out.println("--- MENÚ ---");
        System.out.println("1. Crear Auto");
        System.out.println("2. Crear Camion");
        System.out.println("3. Mostrar total de vehiculos");
        System.out.println("4. Salir");

        opcion = pd.pedirEntero("Elige una opcion :", 1, 4);

         switch (opcion) {
            case 1:
                String marca = pd.pedirCadena("Marca");
                String modelo = pd.pedirCadena("Modelo");
                int anio = pd.pedirEntero("Año" ,0 , 9999);
                double precio = pd.pedirDecimal("Precio" ,0 ,9999);
                int puertas = pd.pedirEntero("Numero de puertas" , 0 , 4);
                 String combustible = pd.pedirCadena("Tipo de combustible");
                
                 Auto auto = new Auto(marca, modelo, anio, precio, puertas, combustible);

                auto.mostrarInfo();
                auto.encender();
                auto.tocarClaxon();
                auto.mostrarPuertas();
                break;

            case 2:

                marca = pd.pedirCadena("Marca");
                modelo = pd.pedirCadena("Modelo");
                anio = pd.pedirEntero("Año" , 0 ,9999);
                precio = pd.pedirDecimal("Precio" , 0 ,99999);
                int carga = pd.pedirEntero("Capacidad de carga" , 0 , 9999);
                int ejes = pd.pedirEntero("Numero de ejes" , 0, 9999);

                Camion camion = new Camion(marca, modelo, anio, precio, carga, ejes);

                camion.mostrarInfo();
                camion.encender();
                camion.cargarMercancia();
                camion.mostrarCapacidad();

                break;
                case 3:
                    System.out.println("Total de vehiculos creados: " + Vehiculo.totalVehiculos);
                    break;
        
     } 
  }
}