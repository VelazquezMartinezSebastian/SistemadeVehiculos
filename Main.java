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
        
    }
    
}
