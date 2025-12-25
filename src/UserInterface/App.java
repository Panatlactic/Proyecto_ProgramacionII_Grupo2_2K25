package UserInterface;
// Importamos la capa DAC para usar el Helper
import DAC.SQLiteDataHelper; 

public class App {
    public static void main(String[] args) {
        System.out.println("--- Iniciando Sistema de Asistencia ---");

        // 1. Inicializar la base de datos (Capa DAC)
        // Esto crea el archivo .db y la tabla ESTUDIANTES si no existen
        SQLiteDataHelper.inicializarBaseDatos();

        // 2. Aquí llamarías a tu menú o ventana principal
        System.out.println("Sistema listo para usarse.");
        
        // Ejemplo: MenuPrincipal menu = new MenuPrincipal();
        // menu.mostrar();
    }
}
