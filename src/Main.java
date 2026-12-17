/**
 * Clase principal que inicia la ejecución del cotizador PC Norte.
 */
public class Main {
    /**
     * Punto de entrada de la aplicación.
     *
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        SistemaPCNorte sistema = new SistemaPCNorteImpl();
        sistema.cargarDatos();
        sistema.iniciarSesion();
        sistema.ejecutarMenu();
    }
}
